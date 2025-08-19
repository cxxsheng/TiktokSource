package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0AZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269110AZu {
    public static long LIZ(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv12.ut.num", "palon", "java/lang/Throwable", ProfileManager.VERSION);
            return 0L;
        }
    }
}
