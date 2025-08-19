package X;

import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;

/* renamed from: X.0g1F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153700g1F {
    public static long LIZ() {
        long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
        if (currentTimeStamp <= 0) {
            return System.currentTimeMillis();
        }
        return currentTimeStamp;
    }
}
