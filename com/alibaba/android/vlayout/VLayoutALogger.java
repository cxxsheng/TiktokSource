package com.alibaba.android.vlayout;

/* loaded from: classes46.dex */
public class VLayoutALogger {
    public static VLayoutALog logger;

    public static void d(String str, String str2) {
        VLayoutALog vLayoutALog = logger;
        if (vLayoutALog != null) {
            vLayoutALog.d(str, str2);
        }
    }

    public static void i(String str, String str2) {
        VLayoutALog vLayoutALog = logger;
        if (vLayoutALog != null) {
            vLayoutALog.i(str, str2);
        }
    }

    public static void v(String str, String str2) {
        VLayoutALog vLayoutALog = logger;
        if (vLayoutALog != null) {
            vLayoutALog.v(str, str2);
        }
    }
}
