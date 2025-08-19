package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;

/* renamed from: X.0eQB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1092280eQB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ActionsManager.ActionType.values().length];
        try {
            iArr[ActionsManager.ActionType.FAVORITE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.DOWNLOAD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.SAVE_LOCAL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.DELETE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.DOWNLOADING.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.SCAN_QR_CODE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.COLLECT_TO_EMOJI.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.UPDATE_REMINDER.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.SHOOT_SAME.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.SHOOT_DUET.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.WHY_SEE_AD.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.SELF_AD.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.NORMAL_REPORT.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.AD_REPORT.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.AD_COMMENT.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.LIVE_REPORT.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.NOT_INTERESTED.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.DISLIKE.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.REPOST.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.FOLLOW.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.UNFOLLOW.ordinal()] = 21;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.SEARCH_SAME_STYLE.ordinal()] = 22;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.NOT_SEE_HIM.ordinal()] = 23;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.CANCEL_NOT_SEE_HIM.ordinal()] = 24;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.FEED_LIVE_SHARE.ordinal()] = 25;
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.REMOVE_FRIEND.ordinal()] = 26;
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.PERMISSION.ordinal()] = 27;
        } catch (NoSuchFieldError e27) {
            CatcherTrace.reportThrowable(e27, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.ECOM_PRODUCT_CARD.ordinal()] = 28;
        } catch (NoSuchFieldError e28) {
            CatcherTrace.reportThrowable(e28, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.NOT_SEE_SIYU_PRODUCT_CARD.ordinal()] = 29;
        } catch (NoSuchFieldError e29) {
            CatcherTrace.reportThrowable(e29, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.EXTERNAL_SHARE.ordinal()] = 30;
        } catch (NoSuchFieldError e30) {
            CatcherTrace.reportThrowable(e30, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.CREATE_MIX.ordinal()] = 31;
        } catch (NoSuchFieldError e31) {
            CatcherTrace.reportThrowable(e31, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.REWARD.ordinal()] = 32;
        } catch (NoSuchFieldError e32) {
            CatcherTrace.reportThrowable(e32, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.LIVE_OPT_RECOMMEND.ordinal()] = 33;
        } catch (NoSuchFieldError e33) {
            CatcherTrace.reportThrowable(e33, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.BULLET_SCREEN.ordinal()] = 34;
        } catch (NoSuchFieldError e34) {
            CatcherTrace.reportThrowable(e34, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.DRAFT.ordinal()] = 35;
        } catch (NoSuchFieldError e35) {
            CatcherTrace.reportThrowable(e35, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.PUBLISH_PRIVATE.ordinal()] = 36;
        } catch (NoSuchFieldError e36) {
            CatcherTrace.reportThrowable(e36, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.ADD_WATCH_LATER.ordinal()] = 37;
        } catch (NoSuchFieldError e37) {
            CatcherTrace.reportThrowable(e37, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsManager.ActionType.ADD_CACHE_VIDEO.ordinal()] = 38;
        } catch (NoSuchFieldError e38) {
            CatcherTrace.reportThrowable(e38, "c.s.a.u.aw.f.ui.mas1.ActionsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
