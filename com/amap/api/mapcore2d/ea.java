package com.amap.api.mapcore2d;

/* loaded from: classes41.dex */
public class ea {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public int f;
    public int g;
    public String h;
    public boolean i;
    public boolean j;
    public boolean k;

    public String a() {
        return this.a;
    }

    public String b() {
        return this.h;
    }

    public String c() {
        return this.d;
    }

    public boolean d() {
        return this.i;
    }

    public boolean e() {
        return this.j;
    }

    public boolean f() {
        return this.k;
    }

    public void a(boolean z) {
        this.j = z;
    }

    public ea(String str, String str2, String str3, boolean z) {
        this(str, str2, str3, false, z);
    }

    public ea(String str, String str2, String str3, boolean z, boolean z2) {
        this.a = str;
        this.h = str2;
        this.i = z;
        this.k = z2;
        try {
            String[] strArrSplit = str.split("/");
            int length = strArrSplit.length;
            if (length <= 1) {
                return;
            }
            String str4 = strArrSplit[length - 1];
            this.b = str4;
            String[] strArrSplit2 = str4.split("_");
            this.c = strArrSplit2[0];
            this.d = strArrSplit2[2];
            this.e = strArrSplit2[1];
            this.f = Integer.parseInt(strArrSplit2[3]);
            this.g = Integer.parseInt(strArrSplit2[4].split("\\.")[0]);
        } catch (Throwable th) {
            eh.a(th, "DexDownloadItem", "DexDownloadItem");
        }
    }
}
