package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.experiment.PushGuideReverseExperiment;

@ABKey("im_message_top_push_guide_with_reverse")
/* renamed from: X.0fBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121790fBm {
    public static final boolean LIZ;

    static {
        boolean z = true;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMMessageTopPushGuideOptV3WithReverse", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getBooleanValue(true, "im_message_top_push_guide_with_reverse", 31744, true)) {
            if (!PushGuideReverseExperiment.LIZ()) {
            }
            LIZ = z;
        }
        z = false;
        LIZ = z;
    }
}
