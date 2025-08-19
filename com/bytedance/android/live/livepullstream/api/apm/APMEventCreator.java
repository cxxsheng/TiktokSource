package com.bytedance.android.live.livepullstream.api.apm;

import com.bytedance.android.live.livepullstream.api.apm.APMEvent;

/* loaded from: classes16.dex */
public class APMEventCreator {
    public static APMEvent create(APMEvent.Level level, String str) {
        APMEvent aPMEvent = new APMEvent();
        aPMEvent.LIZ(str);
        aPMEvent.LIZIZ(level);
        aPMEvent.LIZLLL(System.currentTimeMillis());
        return aPMEvent;
    }

    public static APMEvent create(APMEvent.Level level, String str, long j) {
        APMEvent aPMEvent = new APMEvent();
        aPMEvent.LIZ(str);
        aPMEvent.LIZIZ(level);
        aPMEvent.LIZLLL(j);
        return aPMEvent;
    }

    public static APMEvent create(APMEvent.Level level, String str, String str2) {
        APMEvent aPMEvent = new APMEvent();
        aPMEvent.LIZ(str);
        aPMEvent.LIZIZ(level);
        aPMEvent.LIZJ(str2);
        aPMEvent.LIZLLL(System.currentTimeMillis());
        return aPMEvent;
    }
}
