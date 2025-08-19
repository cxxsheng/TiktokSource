package com.alipay.sdk.m.f0;

import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes3.dex */
public class c extends a {
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k = "";

    public String a() {
        String str = this.f;
        return str == null ? "0" : str;
    }

    public boolean b() {
        return ProfileManager.VERSION.equals(this.e);
    }

    public int c() {
        return this.a ? com.alipay.sdk.m.z.a.a(this.c) ? 2 : 1 : "APPKEY_ERROR".equals(this.b) ? 3 : 2;
    }
}
