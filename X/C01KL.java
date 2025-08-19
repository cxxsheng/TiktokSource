package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

@NoCache
@ABKey("csr_color_correction_mode_ab")
/* renamed from: X.01KL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KL {
    public static boolean LIZ() {
        try {
            if (!ABManager.getInstance().getBooleanValue(false, "csr_color_correction_mode_ab", 31744, false)) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ab.csr1", "iso", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
