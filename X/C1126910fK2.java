package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;

/* renamed from: X.0fK2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126910fK2 {
    public static boolean LIZ = true;

    public static float LIZ(float f) {
        float f2;
        try {
            ALog.d("VideoCountPendant", "formatRewardAmount= " + f);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.man.vid61", "grewcas2amoptesi", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.d("VideoCountPendant", "error message = " + th.getMessage());
        }
        if (f >= 100.0f) {
            f2 = 16.0f;
        } else if (f >= 10.0f) {
            f2 = 18.0f;
        } else {
            f2 = 20.0f;
        }
        ALog.d("VideoCountPendant", "getRewardCashAmountOpenTextSize result= " + f2);
        return f2;
    }
}
