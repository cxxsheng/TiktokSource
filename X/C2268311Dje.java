package X;

import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Dje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2268311Dje {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FormatLiveEvent$FormatCommonEvent.CODE.values().length];
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_SWIPE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.servicelogic.FormatLiveEngineServiceLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_CLOSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.for.l.ri.servicelogic.FormatLiveEngineServiceLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_PUBLISH_SUCCESS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.for.l.ri.servicelogic.FormatLiveEngineServiceLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_DELETE_PLAY_SUCCESS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.for.l.ri.servicelogic.FormatLiveEngineServiceLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_CALL.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.for.l.ri.servicelogic.FormatLiveEngineServiceLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_TIME_OUT.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.for.l.ri.servicelogic.FormatLiveEngineServiceLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
