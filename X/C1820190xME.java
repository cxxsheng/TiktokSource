package X;

import com.bytedance.android.xr.utils.XrLiveHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xME, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1820190xME {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XrLiveHelper.ExitLiveScene.values().length];
        try {
            iArr[XrLiveHelper.ExitLiveScene.ACCEPT_CALLING_PUSH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.ut.XrLiveHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrLiveHelper.ExitLiveScene.CLICK_BACKGROUND_NOTIFICATION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.ut.XrLiveHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrLiveHelper.ExitLiveScene.CLICK_OFFSITE_PUSH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.x.ut.XrLiveHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrLiveHelper.ExitLiveScene.MISS_CALL_GREEN_BTN.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.x.ut.XrLiveHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrLiveHelper.ExitLiveScene.MISS_CALL_WHITE_CONTENT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.x.ut.XrLiveHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrLiveHelper.ExitLiveScene.CLICK_OPEN_CALL.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.x.ut.XrLiveHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
