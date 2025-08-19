package com.bytedance.android.ec.model.utils;

import android.os.SystemClock;
import kotlin.jvm.JvmStatic;

/* loaded from: classes7.dex */
public final class ECTimeUtil {
    public static final ECTimeUtil INSTANCE = new ECTimeUtil();
    public static long LIZ;

    @JvmStatic
    public static final void updateServerTime(long j) {
        long jCurrentTimeMillis = 0;
        if (j > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - j;
        }
        LIZ = jCurrentTimeMillis;
    }

    public final long convertServerToLocalTimeSinceBoot(long j) {
        return (SystemClock.elapsedRealtime() + (j + LIZ)) - System.currentTimeMillis();
    }
}
