package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_tab_fps_opt_v2_exp")
/* renamed from: X.0ISB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISB {

    @Group(isDefault = true, value = "默认")
    public static final C1862300yS9 LIZ;
    public static final C1862300yS9 LIZIZ;

    static {
        C1862300yS9 c1862300yS9 = new C1862300yS9(false, false, false, false, false);
        LIZ = c1862300yS9;
        try {
            C1862300yS9 c1862300yS92 = (C1862300yS9) ABManager.getInstance().getValueSafely(true, "im_tab_fps_opt_v2_exp", 31744, C1862300yS9.class, c1862300yS9);
            if (c1862300yS92 != null) {
                c1862300yS9 = c1862300yS92;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMTabFpsOptV2Exp", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c1862300yS9 = LIZ;
        }
        LIZIZ = c1862300yS9;
    }
}
