package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CpY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246491CpY {
    public static final boolean LIZ(C1540640q5L c1540640q5L, String relativePath) {
        Intrinsics.checkNotNullParameter(c1540640q5L, "<this>");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        try {
            return c1540640q5L.LIZ(relativePath);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.ui.ico4", "exi1saf1", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static final String LIZIZ(C1540640q5L c1540640q5L, String relativePath) {
        Intrinsics.checkNotNullParameter(c1540640q5L, "<this>");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        try {
            return c1540640q5L.LIZIZ(relativePath);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.ui.ico4", "gbunpatsaf1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
