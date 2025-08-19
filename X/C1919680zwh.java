package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0zwh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919680zwh {
    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZJ() || LIZ() == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZ() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int LIZ() {
        int iIntValue = 0;
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "locallife_shelf_screen_experiment");
            if (num != null) {
                iIntValue = num.intValue();
                return iIntValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.LiveLifeShelfHeightExperiment", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return iIntValue;
    }
}
