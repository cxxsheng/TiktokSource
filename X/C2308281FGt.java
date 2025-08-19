package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mammon.audiosdk.enums.SAMICoreCallBackEventType;
import com.mammon.audiosdk.enums.SAMICoreDataType;

/* renamed from: X.1FGt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public /* synthetic */ class C2308281FGt {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[SAMICoreDataType.values().length];
        try {
            iArr[SAMICoreDataType.SAMICoreDataType_AudioBin.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.rea4.str26.TTSStreamSDKImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SAMICoreDataType.SAMICoreDataType_WebSocket_Server_Event.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.st.rea4.str26.TTSStreamSDKImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[SAMICoreCallBackEventType.values().length];
        try {
            iArr2[SAMICoreCallBackEventType.TTS_Started.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.ga.ed.st.rea4.str26.TTSStreamSDKImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[SAMICoreCallBackEventType.TTS_GetResulted.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.ga.ed.st.rea4.str26.TTSStreamSDKImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[SAMICoreCallBackEventType.TTS_Finished.ordinal()] = 3;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.ga.ed.st.rea4.str26.TTSStreamSDKImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[SAMICoreCallBackEventType.TTS_Failed.ordinal()] = 4;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.ga.ed.st.rea4.str26.TTSStreamSDKImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[SAMICoreCallBackEventType.TTS_WebSocketStateChanged.ordinal()] = 5;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.ga.ed.st.rea4.str26.TTSStreamSDKImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
