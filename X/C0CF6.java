package X;

import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum;

/* renamed from: X.0CF6, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0CF6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        DIAweTypeEnum.values();
        try {
            DIAweTypeEnum.DI_KTV.ordinal();
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.LiveHostSocial$InviteFriendsConfigImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            DIAweTypeEnum.DI_VIDEO.ordinal();
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.LiveHostSocial$InviteFriendsConfigImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            DIAweTypeEnum.DI_VOICE.ordinal();
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.l.liv3.LiveHostSocial$InviteFriendsConfigImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            DIAweTypeEnum.DI_SHORT_VIDEO.ordinal();
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.l.liv3.LiveHostSocial$InviteFriendsConfigImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            DIAweTypeEnum.DI_AUDIENCE.ordinal();
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.l.liv3.LiveHostSocial$InviteFriendsConfigImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            DIAweTypeEnum.DI_FAMILIAR_KTV.ordinal();
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.l.liv3.LiveHostSocial$InviteFriendsConfigImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr = new int[IMiddlewareHostSocial.InviteFriendsConfig.RoomType.values().length];
        try {
            iArr[IMiddlewareHostSocial.InviteFriendsConfig.RoomType.KTV.ordinal()] = 1;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.l.liv3.LiveHostSocial$InviteFriendsConfigImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMiddlewareHostSocial.InviteFriendsConfig.RoomType.VIDEO_CHAT.ordinal()] = 2;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.l.liv3.LiveHostSocial$InviteFriendsConfigImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMiddlewareHostSocial.InviteFriendsConfig.RoomType.VOICE_CHAT.ordinal()] = 3;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.l.liv3.LiveHostSocial$InviteFriendsConfigImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMiddlewareHostSocial.InviteFriendsConfig.RoomType.SHORT_VIDEO.ordinal()] = 4;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.l.liv3.LiveHostSocial$InviteFriendsConfigImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMiddlewareHostSocial.InviteFriendsConfig.RoomType.FAMILIAR_KEV.ordinal()] = 5;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.l.liv3.LiveHostSocial$InviteFriendsConfigImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMiddlewareHostSocial.InviteFriendsConfig.RoomType.AUDIENCE.ordinal()] = 6;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.l.liv3.LiveHostSocial$InviteFriendsConfigImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
