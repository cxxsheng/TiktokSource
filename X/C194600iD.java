package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_enter_chat_optimize_message_model_load_v2_mob")
/* renamed from: X.00iD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C194600iD {
    public static final int LIZ;

    static {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "im_enter_chat_optimize_message_model_load_v2_mob", 31744, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.pre1.cha.AbIMEnterChatOptimizeMessageModelLoadV2Mob", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }
}
