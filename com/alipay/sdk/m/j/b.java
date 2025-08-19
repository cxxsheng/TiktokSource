package com.alipay.sdk.m.j;

import O.O;

/* loaded from: classes21.dex */
public class b {
    public static boolean a;
    public static String b;

    public static boolean c() {
        return a;
    }

    public static String d() {
        return b;
    }

    public static String b() {
        c cVarB = c.b(c.DOUBLE_REQUEST.b());
        return a(cVarB.b(), cVarB.a(), "");
    }

    public static String e() {
        c cVarB = c.b(c.PARAMS_ERROR.b());
        return a(cVarB.b(), cVarB.a(), "");
    }

    public static String a() {
        c cVarB = c.b(c.CANCELED.b());
        return a(cVarB.b(), cVarB.a(), "");
    }

    public static void a(String str) {
        b = str;
    }

    public static void a(boolean z) {
        a = z;
    }

    public static String a(int i, String str, String str2) {
        return O.C("resultStatus={", Integer.valueOf(i), "};memo={", str, "};result={", str2, "}");
    }
}
