package X;

import com.bytedance.android.xr.utils.XrLiveHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xMF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1820200xMF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XrLiveHelper.ExitLiveScene.values().length];
        try {
            iArr[XrLiveHelper.ExitLiveScene.MISS_CALL_GREEN_BTN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.ut.XrLiveHelper$exitWatchLiveForVoip$waitExitWatchLiveRunnable$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrLiveHelper.ExitLiveScene.CLICK_OPEN_CALL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.ut.XrLiveHelper$exitWatchLiveForVoip$waitExitWatchLiveRunnable$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrLiveHelper.ExitLiveScene.MISS_CALL_WHITE_CONTENT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.x.ut.XrLiveHelper$exitWatchLiveForVoip$waitExitWatchLiveRunnable$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
