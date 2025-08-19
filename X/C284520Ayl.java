package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Ayl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284520Ayl {
    public static long LIZ(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.ut.liv429", "pantti", "java/lang/NumberFormatException", ProfileManager.VERSION);
            ALogger.e("LiveNtpUtils", e);
            return 0L;
        }
    }
}
