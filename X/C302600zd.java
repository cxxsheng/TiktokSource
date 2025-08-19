package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("live_local_life_change_preload_view")
/* renamed from: X.00zd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C302600zd {
    @JvmStatic
    public static final boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LiveLocalLifeAheadPreloadViewExperiment", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "live_local_life_change_preload_view", 31744, 0) != 1) {
            return false;
        }
        return true;
    }
}
