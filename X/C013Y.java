package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_tab_fps_opt_v1_settings")
/* renamed from: X.013Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013Y {

    @Group(isDefault = true, value = "默认")
    public static final C01F0 LIZ;
    public static final C01F0 LIZIZ;

    static {
        C01F0 c01f0 = new C01F0(5, 10, 15);
        LIZ = c01f0;
        try {
            C01F0 c01f02 = (C01F0) ABManager.getInstance().getValueSafely(true, "im_tab_fps_opt_v1_settings", 31744, C01F0.class, c01f0);
            if (c01f02 != null) {
                c01f0 = c01f02;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMTabFpsOptV1Setting", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c01f0 = LIZ;
        }
        LIZIZ = c01f0;
    }
}
