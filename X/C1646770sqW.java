package X;

import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0sqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1646770sqW {
    public static final int LIZ() {
        if (!LIZIZ() || C1646450sq0.LJIILL().LIZ() < 1) {
            return 0;
        }
        return C1646450sq0.LJIILL().LIZ();
    }

    public static final boolean LIZJ() {
        if (LIZIZ() && C1646450sq0.LJIILL().LIZJ() > 1.0f) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ() {
        try {
            if ((!FoldScreenUtils.LJ() || C1646450sq0.LJIIIIZZ().LIZ()) && !PadConfigUtils.LIZ()) {
                return false;
            }
            if (!C1646450sq0.LJIILL().LIZIZ()) {
                return false;
            }
            return true;
        } catch (ExceptionInInitializerError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.uti.gif24", "isgidibigscropt", "java/lang/ExceptionInInitializerError", ProfileManager.VERSION);
            return false;
        }
    }
}
