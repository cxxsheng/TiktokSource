package com.amap.api.col.s;

import O.O;
import android.os.Build;

/* loaded from: classes41.dex */
public enum cg {
    MIUI("xiaomi"),
    Flyme("meizu"),
    EMUI("huawei"),
    ColorOS("oppo"),
    FuntouchOS("vivo"),
    SmartisanOS("smartisan"),
    AmigoOS("amigo"),
    EUI("letv"),
    Sense("htc"),
    LG("lge"),
    Google("google"),
    NubiaUI("nubia"),
    Other("");

    public String n;
    public int o;
    public String p;
    public String q;
    public String r = Build.MANUFACTURER;

    public final String a() {
        return this.n;
    }

    public final String b() {
        return this.p;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return O.C("ROM{name='", name(), "',versionCode=", Integer.valueOf(this.o), ", versionName='", this.q, "',ma=", this.n, "',manufacturer=", this.r, "'}");
    }

    public final void a(int i) {
        this.o = i;
    }

    public final void b(String str) {
        this.q = str;
    }

    public final void a(String str) {
        this.p = str;
    }

    cg(String str) {
        this.n = str;
    }
}
