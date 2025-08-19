package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveInviteCardStatus;

/* renamed from: X.1IXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public /* synthetic */ class C2389201IXz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IncentiveInviteCardStatus.values().length];
        try {
            iArr[IncentiveInviteCardStatus.ACCEPT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.vie.IncentiveChatGroupInviteViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IncentiveInviteCardStatus.PART_ACCEPT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.incentive_chat.im.vie.IncentiveChatGroupInviteViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IncentiveInviteCardStatus.SELF_NO_QUOTA.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.incentive_chat.im.vie.IncentiveChatGroupInviteViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IncentiveInviteCardStatus.GROUP_NO_QUOTA.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.incentive_chat.im.vie.IncentiveChatGroupInviteViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IncentiveInviteCardStatus.TIME_OUT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.i.incentive_chat.im.vie.IncentiveChatGroupInviteViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IncentiveInviteCardStatus.DEFAULT.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.i.incentive_chat.im.vie.IncentiveChatGroupInviteViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IncentiveInviteCardStatus.TO_BE_ACCEPT.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.i.incentive_chat.im.vie.IncentiveChatGroupInviteViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
