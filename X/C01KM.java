package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

@NoCache
@ABKey("protect_eyes_on")
/* renamed from: X.01KM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KM {
    public static boolean LIZ() {
        try {
            if (!ABManager.getInstance().getBooleanValue(false, "protect_eyes_on", 31744, false)) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ab.csr", "iso", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
