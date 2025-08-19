package X;

import com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0x0G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1806570x0G {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ApiShareBaseCtrl.ServerErrorNo.values().length];
        LIZ = iArr;
        try {
            iArr[ApiShareBaseCtrl.ServerErrorNo.GET_USERINFO_FAILED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sha.ShareInfoConverter$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ApiShareBaseCtrl.ServerErrorNo.USER_HAS_NO_PERMISSION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.sha.ShareInfoConverter$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ApiShareBaseCtrl.ServerErrorNo.VIDEO_SHARE_PATH_VERIFY_FAIL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.se.sha.ShareInfoConverter$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ApiShareBaseCtrl.ServerErrorNo.SPECIFY_SHARE_PAGE_VERIFY_FAIL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.ap.m.se.sha.ShareInfoConverter$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ApiShareBaseCtrl.ServerErrorNo.SHARE_CHANNEL_BLOCKED.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.bd.ap.m.se.sha.ShareInfoConverter$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
