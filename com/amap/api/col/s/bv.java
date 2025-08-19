package com.amap.api.col.s;

import android.text.TextUtils;
import com.GlobalProxyLancet;

/* loaded from: classes41.dex */
public final class bv {
    public String a;
    public String b;
    public int c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String[] l;

    public final void a() {
        this.c = 1;
    }

    public final String c() {
        return this.g;
    }

    public bv() {
        this.c = 1;
    }

    public final boolean f() {
        if (this.c == 1) {
            return true;
        }
        return false;
    }

    public final String b() {
        if (TextUtils.isEmpty(this.j) && !TextUtils.isEmpty(this.a)) {
            this.j = bw.c(this.a);
        }
        return this.j;
    }

    public final String d() {
        if (TextUtils.isEmpty(this.h) && !TextUtils.isEmpty(this.b)) {
            this.h = bw.c(this.b);
        }
        return this.h;
    }

    public static class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public boolean e = true;
        public String f = "standard";
        public String[] g;

        public final bv a() throws bj {
            if (this.g != null) {
                return new bv(this, (byte) 0);
            }
            throw new bj("sdk packages is null");
        }

        public final a a(boolean z) {
            this.e = z;
            return this;
        }

        public final a a(String str) {
            this.b = str;
            return this;
        }

        public final a a(String[] strArr) {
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

    public final String e() {
        if (TextUtils.isEmpty(this.k) && !TextUtils.isEmpty(this.f)) {
            this.k = bw.c(this.f);
        }
        if (TextUtils.isEmpty(this.k)) {
            this.k = "standard";
        }
        return this.k;
    }

    public final String[] g() {
        String[] strArr = this.l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.e)) {
            this.l = a(bw.c(this.e));
        }
        return (String[]) this.l.clone();
    }

    public static String[] a(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static String a(String[] strArr) {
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

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (bv.class != obj.getClass()) {
            return false;
        }
        try {
            if (this.j.equals(((bv) obj).j) && this.g.equals(((bv) obj).g)) {
                if (this.h.equals(((bv) obj).h)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public bv(a aVar) {
        this.c = 1;
        this.g = aVar.a;
        this.h = aVar.b;
        this.j = aVar.c;
        this.i = aVar.d;
        this.c = aVar.e ? 1 : 0;
        this.k = aVar.f;
        this.l = aVar.g;
        this.b = bw.b(this.h);
        this.a = bw.b(this.j);
        this.d = bw.b(this.i);
        this.e = bw.b(a(this.l));
        this.f = bw.b(this.k);
    }

    public /* synthetic */ bv(a aVar, byte b) {
        this(aVar);
    }
}
