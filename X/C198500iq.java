package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;

@ABKey("deeplink_config_preload_opt_ab")
/* renamed from: X.00iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C198500iq {
    public static final boolean LIZ;

    static {
        boolean booleanValue = false;
        try {
            if (!NewUserFirstLaunchOptAB.LIZIZ()) {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "deeplink_config_preload_opt_ab", 31744, false);
            } else {
                booleanValue = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.DeeplinkConfigPreloadOptAB", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
