package com.amap.api.mapcore2d;

import android.content.Context;
import java.lang.Thread;

/* loaded from: classes41.dex */
public class dl {
    public static dl a;
    public Thread.UncaughtExceptionHandler b;
    public boolean c = true;

    public void a() {
    }

    public void a(Context context, da daVar, boolean z) {
    }

    public void a(da daVar, String str, String str2) {
    }

    public void a(Throwable th, int i, String str, String str2) {
    }

    public static void a(Throwable th, String str, String str2) {
        dl dlVar = a;
        if (dlVar != null) {
            dlVar.a(th, 1, str, str2);
        }
    }
}
