package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12uF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19946012uF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        try {
            runnable.run();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.ut.mls1", "safru", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "safeRun error, please check!!");
        }
    }

    public static void LIZIZ(Runnable runnable, boolean z) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (z) {
            return;
        }
        try {
            runnable.run();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.ut.mls1", "safru", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "safeRun error, please check!!");
        }
    }
}
