package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_share_merge_refactor_send_fail_opt")
/* renamed from: X.0Miy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580490Miy {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        int intValue = 30;
        boolean z = true;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "im_share_merge_refactor_send_fail_opt", 31744, 30);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMShareMergeRefactorCopySendFailOpt", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = intValue;
        if (intValue <= 0 || !C580520Mj1.LIZIZ) {
            z = false;
        }
        LIZIZ = z;
    }
}
