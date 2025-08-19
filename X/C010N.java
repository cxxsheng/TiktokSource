package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("live_life_shelf_reuse")
/* renamed from: X.010N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010N {
    @JvmStatic
    public static final boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv537", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "live_life_shelf_reuse", 31744, 1) != 1) {
            return false;
        }
        return true;
    }
}
