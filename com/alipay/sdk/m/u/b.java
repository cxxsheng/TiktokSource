package com.alipay.sdk.m.u;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* loaded from: classes21.dex */
public class b {
    public static long b = -1;

    public static synchronized boolean a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - b >= PageSessionHandleDelay.DEFAULT) {
            b = jElapsedRealtime;
            return false;
        }
        return true;
    }
}
