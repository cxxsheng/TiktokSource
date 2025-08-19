package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("live_life_shelf_tab_strategy")
/* renamed from: X.0Uir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784260Uir {
    @JvmStatic
    public static final int LIZIZ() {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "live_life_shelf_tab_strategy", 31744, 0);
            return intValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LiveLocalLifeShelfTabStrategyExperiment", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            return intValue;
        }
    }

    @JvmStatic
    public static final int LIZ() {
        if (LIZIZ() != 1 && LIZIZ() != 3 && LIZIZ() != 4) {
            if (LIZIZ() == 2) {
                return 100;
            }
            return -1;
        }
        return 20;
    }
}
