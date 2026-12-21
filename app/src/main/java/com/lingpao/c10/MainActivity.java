package com.lingpao.c10;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.content.SharedPreferences;

public class MainActivity extends Activity {
    int bg=Color.rgb(9,16,27), panel=Color.rgb(20,31,46), muted=Color.rgb(151,169,190), cyan=Color.rgb(68,190,220);
    LinearLayout root;
    SharedPreferences prefs;
    int dp(float v){ return (int)(v*getResources().getDisplayMetrics().density+.5f); }
    public void onCreate(Bundle b){ super.onCreate(b); getWindow().setStatusBarColor(bg); getWindow().setNavigationBarColor(bg); prefs=getSharedPreferences("vehicle",0); home(); }
    TextView text(String s,int size,int color){ TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color); return t; }
    void addText(LinearLayout box,String s,int size,int color){ TextView t=text(s,size,color); t.setPadding(0,dp(5),0,dp(5)); box.addView(t); }
    LinearLayout card(String title){ LinearLayout c=new LinearLayout(this); c.setOrientation(1); c.setPadding(dp(16),dp(12),dp(16),dp(12)); c.setBackgroundColor(panel); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.setMargins(0,dp(7),0,dp(7)); root.addView(c,p); addText(c,title,16,Color.WHITE); return c; }
    void buttonRow(LinearLayout c,String[] labels){ LinearLayout row=new LinearLayout(this); row.setGravity(Gravity.CENTER); for(String s:labels){ Button b=new Button(this); b.setText(s); b.setTextSize(11); b.setOnClickListener(v->Toast.makeText(this,"该功能将在云控接口验证后启用",Toast.LENGTH_SHORT).show()); row.addView(b,new LinearLayout.LayoutParams(0,dp(48),1)); } c.addView(row); }
    void home(){
        root=new LinearLayout(this); root.setOrientation(1); root.setPadding(dp(16),dp(12),dp(16),dp(12)); root.setBackgroundColor(bg);
        ScrollView scroll=new ScrollView(this); scroll.addView(root); setContentView(scroll);
        TextView head=text("零跑 C10   ·   CONTROL",19,Color.WHITE); head.setTypeface(null,Typeface.BOLD); root.addView(head);
        addText(root,"车辆外观：天幕灰     版本 0.1.0",12,muted);
        LinearLayout car=card("车辆状态");
        TextView art=text("      ╱￣￣￣￣￣￣￣￣╲\n   ──  零 跑   C10  ──\n      ╲＿＿＿＿＿＿＿＿╱",24,cyan); art.setGravity(Gravity.CENTER); art.setPadding(0,dp(18),0,dp(18)); car.addView(art);
        addText(car,"车辆云端连接尚未配置",12,muted);
        LinearLayout info=card("轮胎状态                         车辆位置");
        addText(info,"胎压 / 胎温：连接车辆后读取",13,muted);
        LinearLayout quick=card("快捷控车");
        buttonRow(quick,new String[]{"锁车","解锁","寻车","哨兵"});
        buttonRow(quick,new String[]{"车窗","遮阳帘","尾门","电池预热"});
        LinearLayout ac=card("空调控制");
        addText(ac,"空调状态：未连接车辆",13,muted);
        buttonRow(ac,new String[]{"制冷","制热","通风"});
        addText(ac,"温度与风量控制将在接口验证后开放。",12,muted);
        LinearLayout bottom=card("车辆与露营");
        addText(bottom,"四门 / 四窗：等待车辆数据",13,muted);
        addText(bottom,"露营监测：温度自动化尚未启用",13,muted);
        Button settings=new Button(this); settings.setText("账号与车辆设置"); settings.setOnClickListener(v->settings()); root.addView(settings);
        addText(root,"说明：当前为可安装的界面预览版，按钮不会向车辆发送指令。",11,muted);
    }
    void settings(){
        root=new LinearLayout(this); root.setOrientation(1); root.setPadding(dp(18),dp(18),dp(18),dp(18)); root.setBackgroundColor(bg);
        ScrollView sc=new ScrollView(this); sc.addView(root); setContentView(sc);
        addText(root,"账号与车辆设置",21,Color.WHITE);
        addText(root,"信息仅保存在本机；请勿在共享设备上填写。",12,muted);
        EditText phone=field("手机号", "phone"); EditText code=field("短信验证码", "code"); EditText pwd=field("车辆操作密码", "pwd");
        code.setInputType(2); pwd.setInputType(129);
        Button save=new Button(this); save.setText("保存设置"); save.setOnClickListener(v->{ prefs.edit().putString("phone",phone.getText().toString()).putString("code",code.getText().toString()).putString("pwd",pwd.getText().toString()).apply(); Toast.makeText(this,"已保存到本机",0).show(); });
        root.addView(save);
        Button back=new Button(this); back.setText("返回首页"); back.setOnClickListener(v->home()); root.addView(back);
    }
    EditText field(String hint,String key){ EditText e=new EditText(this); e.setSingleLine(true); e.setHint(hint); e.setTextColor(Color.WHITE); e.setHintTextColor(muted); e.setText(prefs.getString(key,"")); root.addView(e); return e; }
}
