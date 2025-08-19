package com.amap.api.col.s;

import java.lang.Thread;

/* loaded from: classes41.dex */
public class ci {
    public static ci a;
    public Thread.UncaughtExceptionHandler b;
    public boolean c = true;

    public void a() {
    }

    public void a(bv bvVar, String str, String str2) {
    }

    public void a(bv bvVar, boolean z) {
    }

    public void a(Throwable th, int i, String str, String str2) {
    }

    public static void a(Throwable th, String str, String str2) {
        ci ciVar = a;
        if (ciVar != null) {
            ciVar.a(th, 1, str, str2);
        }
    }
}
