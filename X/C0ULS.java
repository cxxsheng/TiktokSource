package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_skylight_fold_exp_preload")
/* renamed from: X.0ULS, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0ULS {
    public static final boolean LIZ;

    static {
        boolean z = true;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMSkylightFoldPreloadExt", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!ABManager.getInstance().getBooleanValue(true, "im_skylight_fold_exp_preload", 31744, false) || !C962640b35.LIZIZ) {
            z = false;
        }
        LIZ = z;
    }
}
