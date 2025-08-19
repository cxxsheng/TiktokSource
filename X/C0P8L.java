package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IAudioDiagnosisReasonEnumParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P8L, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P8L {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IAudioDiagnosisReasonEnumParam.values().length];
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonNoAbnormality.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonCaptureMutedData.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonCaptureFrameRateZero.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonPlaybackFrameRateZero.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonPermissionDenied.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonAndroidDeviceOccupied.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonSpeakerSystemMuted.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonLowSpeakerSystemVolume.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonLowCaptureLevel.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonHighAecSuppression.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonHighMediaPlayerLevel.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonCaptureDeviceNotStart.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonLowCaptureVolume.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonCaptureFrameRateError.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonPlaybackFrameRateError.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.b.a.li.rev1.se.livecore.MainAudioDiagnosisReason$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
