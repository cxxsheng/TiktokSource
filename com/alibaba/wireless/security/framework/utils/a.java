package com.alibaba.wireless.security.framework.utils;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes41.dex */
public class a {
    public static String a = "SGFramework";
    public static String b = "SGTIME";
    public static boolean c;

    public static String a() {
        if (c) {
            return ThreadMethodProxy.currentThread().getStackTrace()[3].getMethodName();
        }
        return null;
    }

    public static void a(String str) {
    }

    public static void a(String str, String str2, String str3, long j) {
    }

    public static void a(String str, Throwable th) {
    }

    public static long b() {
        if (c) {
            return System.currentTimeMillis();
        }
        return 0L;
    }

    public static void b(String str) {
    }
}
