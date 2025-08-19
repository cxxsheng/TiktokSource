package X;

import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.model.FormatLiveErrorStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Djb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2268281Djb {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[FormatLiveEvent$FormatCommonEvent.CODE.values().length];
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.RTC_ERROR_RETRY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.servicelogic.FormatLiveErrorLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.RTC_DISCONNECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.for.l.ri.servicelogic.FormatLiveErrorLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.JOIN_RTC_FAIL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.for.l.ri.servicelogic.FormatLiveErrorLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.RTC_ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.for.l.ri.servicelogic.FormatLiveErrorLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.RESUME_ERROR.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.for.l.ri.servicelogic.FormatLiveErrorLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.RTC_SERVERJOIN.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.for.l.ri.servicelogic.FormatLiveErrorLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[FormatLiveErrorStatus.values().length];
        try {
            iArr2[FormatLiveErrorStatus.ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.for.l.ri.servicelogic.FormatLiveErrorLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[FormatLiveErrorStatus.LOADING.ordinal()] = 2;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.for.l.ri.servicelogic.FormatLiveErrorLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[FormatLiveErrorStatus.NORMAL.ordinal()] = 3;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.a.for.l.ri.servicelogic.FormatLiveErrorLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
