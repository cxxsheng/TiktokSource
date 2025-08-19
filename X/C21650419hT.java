package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;

/* renamed from: X.19hT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public /* synthetic */ class C21650419hT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AppLog.ActionQueueType.values().length];
        LIZ = iArr;
        try {
            iArr[AppLog.ActionQueueType.EVENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.SAVE_MISC_LOG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.PAGE_START.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.PAGE_END.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.IMAGE_SAMPLE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.API_SAMPLE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.CONFIG_UPDATE.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.UA_UPDATE.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.SAVE_ANR_TAG.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.SAVE_DNS_REPORT.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.CUSTOMER_HEADER_UPDATE.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.DEVICE_ID_UPDATE.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.UPDATE_GOOGLE_AID.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.UPDATE_APP_LANGUAGE_REGION.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.CLEAR_WHEN_SWITCH_CHILD_MODE.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.RESET_WHEN_SWITCH_CHILD_MODE.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.FLUSH_EVENT.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.UPDATE_USER_UNIQUE_ID.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.FLUSH_HISTORY_SESSION.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[AppLog.ActionQueueType.INIT_PRIORITY.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.s.a.com.app1.AppLog$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
