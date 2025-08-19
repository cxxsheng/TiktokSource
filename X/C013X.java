package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_tab_fps_opt_v1_exp")
/* renamed from: X.013X, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013X {

    @Group(isDefault = true, value = "默认")
    public static final C01FT LIZ;
    public static final C01FT LIZIZ;

    static {
        C01FT c01ft = new C01FT(false, false, false, false);
        LIZ = c01ft;
        try {
            C01FT c01ft2 = (C01FT) ABManager.getInstance().getValueSafely(true, "im_tab_fps_opt_v1_exp", 31744, C01FT.class, c01ft);
            if (c01ft2 != null) {
                c01ft = c01ft2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMTabFpsOptV1Exp", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c01ft = LIZ;
        }
        LIZIZ = c01ft;
    }
}
