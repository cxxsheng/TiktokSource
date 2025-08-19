package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_share_merge_refactor_msg_des")
/* renamed from: X.00oA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C231500oA {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        int intValue;
        boolean z = true;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "im_share_merge_refactor_msg_des", 31744, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMShareMergeRefactorMsgDes", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            intValue = 0;
        }
        LIZ = intValue;
        if (intValue <= 0) {
            z = false;
        }
        LIZIZ = z;
    }
}
