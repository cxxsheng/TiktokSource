package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.locks.Lock;

/* renamed from: X.0cYR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020520cYR {
    public static void LIZ(Lock lock) {
        if (lock != null) {
            try {
                lock.unlock();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.fee125", "nocal1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
