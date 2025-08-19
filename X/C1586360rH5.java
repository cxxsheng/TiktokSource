package X;

import com.bytedance.android.livesdk.interactivity.chatchannel.model.ChannelLinkUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0rH5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1586360rH5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChannelLinkUserInfo.ChannelUserRole.values().length];
        try {
            iArr[ChannelLinkUserInfo.ChannelUserRole.Audience.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.w.ada.vie20.ChannelMemberListItemViewBinder$ItemViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChannelLinkUserInfo.ChannelUserRole.Guest.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.cha71.w.ada.vie20.ChannelMemberListItemViewBinder$ItemViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChannelLinkUserInfo.ChannelUserRole.LinkApplicant.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.int.cha71.w.ada.vie20.ChannelMemberListItemViewBinder$ItemViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChannelLinkUserInfo.ChannelUserRole.LinkInvitee.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.int.cha71.w.ada.vie20.ChannelMemberListItemViewBinder$ItemViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChannelLinkUserInfo.ChannelUserRole.GuestApplicant.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.int.cha71.w.ada.vie20.ChannelMemberListItemViewBinder$ItemViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
