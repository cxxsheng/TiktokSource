package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LaunchABCallOpt;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.utils.GsonUtil;

@ABKey("scalpel_launch_auto_start_config")
/* renamed from: X.01IA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01IA {

    @Group(isDefault = true)
    public static final C01IJ LIZ = new C01IJ(false, 3, false, PageSessionHandleDelay.DEFAULT, 4000, false);

    public static C01IJ LIZIZ() {
        try {
            C01IJ c01ij = (C01IJ) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_simple_launch_monitor", 1).getString("keva_key_simple_launch", ""), C01IJ.class);
            if (c01ij == null) {
                return LIZ;
            }
            return c01ij;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.sca10", "gloccon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }

    public static C01IJ LIZ() {
        if (LaunchABCallOpt.LIZ()) {
            try {
                C01IJ c01ij = (C01IJ) GsonProtectorUtils.fromJson(GsonUtil.getGson(), ((C356901Ka) LaunchABCallOpt.LIZ.getValue()).LIZIZ, C01IJ.class);
                if (c01ij == null) {
                    return LIZ;
                }
                return c01ij;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.sca10", "glauautstcon", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            ABManager aBManager = ABManager.getInstance();
            C01IJ c01ij2 = LIZ;
            C01IJ c01ij3 = (C01IJ) aBManager.getValueSafely(true, "scalpel_launch_auto_start_config", 31744, C01IJ.class, c01ij2);
            if (c01ij3 != null) {
                return c01ij3;
            }
            return c01ij2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.sca10", "glauautstcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
