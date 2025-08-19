package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("profile_launch_first_frame_v2_opt")
/* renamed from: X.0194, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0194 {

    @Group(isDefault = true, value = "默认, 关闭")
    public static final C01FU LIZ;
    public static final C01FU LIZIZ;

    static {
        C01FU c01fu = new C01FU(false, -1L);
        LIZ = c01fu;
        new C01FU(true, 800L);
        try {
            C01FU c01fu2 = (C01FU) ABManager.getInstance().getValueSafely(true, "profile_launch_first_frame_v2_opt", 31744, C01FU.class, c01fu);
            if (c01fu2 != null) {
                c01fu = c01fu2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ex.ProfileLaunchFirstFrameOptV1Exp", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c01fu = LIZ;
        }
        LIZIZ = c01fu;
    }
}
