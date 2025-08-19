package com.amap.api.mapcore2d;

/* loaded from: classes41.dex */
public class q {
    public static float a = 0.9f;
    public static String b = "";
    public static int c = 19;
    public static int d = 3;
    public static String g;
    public static String h;
    public static int l;

    /* renamed from: m, reason: collision with root package name */
    public static int f5216m;
    public static int n;
    public static int o;
    public static volatile da p;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f5217t;
    public static final a e = a.PUBLIC;
    public static final String[] f = {"com.amap.api.mapcore2d", "com.amap.api.maps2d"};
    public static int i = 1;
    public static int j = 256;
    public static int k = 21;
    public static int q = 7;
    public static boolean r = true;
    public static boolean s = true;

    /* loaded from: classes30.dex */
    public enum a {
        PUBLIC,
        ALIBABA,
        CHELIANWAGN,
        U116114
    }

    public static boolean b() {
        return f5217t;
    }

    public static String a() {
        if (c == 18) {
            return "/appmaptile?z=%d&x=%d&y=%d&lang=%s&size=1&scale=1&style=8";
        }
        return "/appmaptile?z=%d&x=%d&y=%d&lang=%s&size=1&scale=1&style=7";
    }

    public static void a(boolean z) {
        f5217t = z;
    }

    public static void b(int i2) {
        d = i2;
    }

    public static void a(int i2) {
        c = i2;
    }
}
