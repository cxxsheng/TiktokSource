package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_share_user_block_no_name")
/* renamed from: X.00iL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C195400iL {
    public static final boolean LIZ;

    static {
        boolean booleanValue = true;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "im_share_user_block_no_name", 31744, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ImShareUserBlockNoName", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
