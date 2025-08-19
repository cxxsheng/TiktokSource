package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.02JJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02JJ {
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

    @JvmStatic
    public static final int LIZIZ() {
        int iIntValue = 0;
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "live_life_shelf_tab_strategy");
            if (num != null) {
                iIntValue = num.intValue();
                return iIntValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.LiveLocalLifeShelfTabStrategyExperiment", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return iIntValue;
    }
}
