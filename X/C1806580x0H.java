package X;

import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0x0H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1806580x0H {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShareAppMsgError.values().length];
        try {
            iArr[ShareAppMsgError.SHARE_CHANNEL_BLOCK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.FILE_NOT_EXIST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.FILE_INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.VIDEO_DURATION_TOO_SHORT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.AUTH_DENY.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.STICKER_ID_AND_CUT_TEMPLATE_ID_BOTH_EXIST.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.STICKER_ID_UNAVAILABLE.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.CUT_TEMPLATE_ID_UNAVAILABLE.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.USE_CUT_TEMPLATE_FAIL.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.PERMISSION_DENIED.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.GET_USERINFO_FAILED.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.USER_HAS_NO_PERMISSION.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.VIDEO_SHARE_PATH_VERIFY_FAIL.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.POI_SPU_ID_REQUIRED.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.POI_SPU_ID_INVALID.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.POI_NOT_LOCATION_PERMISSION.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.UN_SUPPORT_ANCHOR_TYPE.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.POI_AUTH_DENY.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.POI_INFO_LOST.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareAppMsgError.POI_INFO_SUPERFLUOUS.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.b.bd.ap.m.se.cp.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
