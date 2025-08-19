package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1805940wzF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShareAppMsgError.values().length];
        try {
            iArr[ShareAppMsgError.SHARE_CHANNEL_BLOCK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.clo1.lis2.CloudGameMsgListener$shareAppMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.CANNOT_AUTO_SHARE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mi.clo1.lis2.CloudGameMsgListener$shareAppMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.FILE_NOT_EXIST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.mi.clo1.lis2.CloudGameMsgListener$shareAppMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.FILE_NOT_READABLE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.mi.clo1.lis2.CloudGameMsgListener$shareAppMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.VIDEO_FILE_TOO_SHORT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.mi.clo1.lis2.CloudGameMsgListener$shareAppMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.AUTH_DENY.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.mi.clo1.lis2.CloudGameMsgListener$shareAppMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.NO_PERMISSION_SHARE_RECORD_SCREEN.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.mi.clo1.lis2.CloudGameMsgListener$shareAppMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.STICKER_ID_AND_CUT_TEMPLATE_ID_BOTH_EXIST.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.mi.clo1.lis2.CloudGameMsgListener$shareAppMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.STICKER_ID_UNAVAILABLE.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.mi.clo1.lis2.CloudGameMsgListener$shareAppMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.CUT_TEMPLATE_ID_UNAVAILABLE.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.mi.clo1.lis2.CloudGameMsgListener$shareAppMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.USE_CUT_TEMPLATE_FAIL.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.mi.clo1.lis2.CloudGameMsgListener$shareAppMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.PERMISSION_DENIED.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.mi.clo1.lis2.CloudGameMsgListener$shareAppMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.SHARE_IMG_NOT_SUPPORT.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.mi.clo1.lis2.CloudGameMsgListener$shareAppMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
