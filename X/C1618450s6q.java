package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mammon.audiosdk.enums.SAMICoreCallBackEventType;

/* renamed from: X.0s6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1618450s6q {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SAMICoreCallBackEventType.values().length];
        try {
            iArr[SAMICoreCallBackEventType.ASR_WebSocketStateChanged.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.ToolsSearchAsrCoreImpl$coreListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SAMICoreCallBackEventType.ASR_GetResulted.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.plu.ToolsSearchAsrCoreImpl$coreListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SAMICoreCallBackEventType.ASR_Finished.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.plu.ToolsSearchAsrCoreImpl$coreListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SAMICoreCallBackEventType.ASR_Failed.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.plu.ToolsSearchAsrCoreImpl$coreListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
