package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("live_life_refresh_single_card")
/* renamed from: X.010H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010H {
    @JvmStatic
    public static final boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LiveLocalLifeRefreshSingleCardExperiment", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "live_life_refresh_single_card", 31744, 0) != 1) {
            return false;
        }
        return true;
    }
}
