package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveReceiveCardStatus;

/* renamed from: X.0yGP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1855020yGP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IncentiveReceiveCardStatus.values().length];
        try {
            iArr[IncentiveReceiveCardStatus.ACCEPT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.vie.celllogic.IncentiveChatGroupReceiveCellUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IncentiveReceiveCardStatus.RULE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.incentive_chat.im.vie.celllogic.IncentiveChatGroupReceiveCellUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
