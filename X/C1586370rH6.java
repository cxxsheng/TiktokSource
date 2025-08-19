package X;

import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.livesdk.interactivity.chatchannel.model.ChannelLinkUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0rH6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1586370rH6 {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.values().length];
        try {
            iArr[IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.ut.ChannelLinkUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.LEVEL_1.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.cha71.ut.ChannelLinkUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.LEVEL_2.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.int.cha71.ut.ChannelLinkUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.LEVEL_3.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.int.cha71.ut.ChannelLinkUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.LEVEL_4.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.int.cha71.ut.ChannelLinkUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.LEVEL_5.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.int.cha71.ut.ChannelLinkUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[ChannelLinkUserInfo.ChannelUserRole.values().length];
        try {
            iArr2[ChannelLinkUserInfo.ChannelUserRole.LinkApplicant.ordinal()] = 1;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.li.int.cha71.ut.ChannelLinkUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ChannelLinkUserInfo.ChannelUserRole.LinkInvitee.ordinal()] = 2;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.li.int.cha71.ut.ChannelLinkUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
