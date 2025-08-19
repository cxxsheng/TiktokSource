package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440140H7p {
    public final double LIZ() {
        try {
            String strLIZIZ = C440130H7o.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getCpuUsage(...)");
            return Double.parseDouble(strLIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.im.dev25", "gcpusa", "java/lang/Throwable", ProfileManager.VERSION);
            return -1.0d;
        }
    }
}
