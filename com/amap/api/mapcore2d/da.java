package com.amap.api.mapcore2d;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.util.HashMap;
import java.util.Map;

@du(a = "a")
/* loaded from: classes41.dex */
public class da {

    @dv(a = "a1", b = 6)
    public String a;

    @dv(a = "a2", b = 6)
    public String b;

    @dv(a = "a6", b = 2)
    public int c;

    @dv(a = "a3", b = 6)
    public String d;

    @dv(a = "a4", b = 6)
    public String e;

    @dv(a = "a5", b = 6)
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String[] l;

    public static String h() {
        return "a6=1";
    }

    public String b() {
        return this.g;
    }

    public da() {
        this.c = 1;
    }

    public boolean f() {
        if (this.c == 1) {
            return true;
        }
        return false;
    }

    public static class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public boolean e = true;
        public String f = "standard";
        public String[] g;

        public da a() throws cp {
            if (this.g != null) {
                return new da(this);
            }
            throw new cp("sdk packages is null");
        }

        public a a(String str) {
            this.b = str;
            return this;
        }

        public a a(String[] strArr) {
            if (strArr != null) {
                this.g = (String[]) strArr.clone();
            }
            return this;
        }

        public a(String str, String str2, String str3) {
            this.a = str2;
            this.b = str2;
            this.d = str3;
            this.c = str;
        }
    }

    public String c() {
        if (TextUtils.isEmpty(this.h) && !TextUtils.isEmpty(this.b)) {
            this.h = db.c(this.b);
        }
        return this.h;
    }

    public String d() {
        if (TextUtils.isEmpty(this.i) && !TextUtils.isEmpty(this.d)) {
            this.i = db.c(this.d);
        }
        return this.i;
    }

    public int hashCode() {
        dk dkVar = new dk();
        dkVar.a(this.j);
        dkVar.a(this.g);
        dkVar.a(this.h);
        dkVar.a((Object[]) this.l);
        return dkVar.a();
    }

    public String e() {
        if (TextUtils.isEmpty(this.k) && !TextUtils.isEmpty(this.f)) {
            this.k = db.c(this.f);
        }
        if (TextUtils.isEmpty(this.k)) {
            this.k = "standard";
        }
        return this.k;
    }

    public String[] g() {
        String[] strArr = this.l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.e)) {
            this.l = b(db.c(this.e));
        }
        return (String[]) this.l.clone();
    }

    public String a() {
        if (TextUtils.isEmpty(this.j) && !TextUtils.isEmpty(this.a)) {
            this.j = db.c(this.a);
        }
        return this.j;
    }

    public void a(boolean z) {
        this.c = z ? 1 : 0;
    }

    private String[] b(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static String a(String str) {
        HashMap map = new HashMap();
        map.put("a1", db.b(str));
        return dt.a((Map<String, String>) map);
    }

    private String a(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                sb.append(str);
                sb.append(";");
            }
            return sb.toString();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (getClass() != obj.getClass() || hashCode() != ((da) obj).hashCode()) {
            return false;
        }
        return true;
    }

    public da(a aVar) {
        this.c = 1;
        this.g = aVar.a;
        this.h = aVar.b;
        this.j = aVar.c;
        this.i = aVar.d;
        this.c = aVar.e ? 1 : 0;
        this.k = aVar.f;
        this.l = aVar.g;
        this.b = db.b(this.h);
        this.a = db.b(this.j);
        this.d = db.b(this.i);
        this.e = db.b(a(this.l));
        this.f = db.b(this.k);
    }
}
