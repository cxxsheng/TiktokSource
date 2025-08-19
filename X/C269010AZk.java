package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0AZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269010AZk {
    @JvmStatic
    public static final long LIZ(String str) {
        long j = 0;
        if (str != null) {
            try {
                j = Long.parseLong(str);
                return j;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ut.num", "palon", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return j;
    }
}
