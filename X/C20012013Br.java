package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.clientai.core.api.MLLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Br, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20012013Br {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Runnable runnable, String msg) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            runnable.run();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.cli2.co.api.MLCoreSafeUtils", "safru", "java/lang/Throwable", ProfileManager.VERSION);
            MLLogger.ILogger iLogger = C13C1.LIZ;
            if (iLogger == null) {
                iLogger = C13C0.LIZ;
            }
            iLogger.customErrorReport("ml#core_safeRun", msg, th);
        }
    }
}
