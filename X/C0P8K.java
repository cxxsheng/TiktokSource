package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IAudioDiagnosisLevelEnumParam;
import com.bytedance.android.livesdk.revenue.service.livecore.IAudioDiagnosisReasonEnumParam;
import com.ss.avframework.engine.AudioDiagnosisLevel;
import com.ss.avframework.engine.AudioDiagnosisReason;
import com.ss.avframework.engine.AudioDiagnosisResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P8K, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P8K implements InterfaceC643850P7c {
    public final AudioDiagnosisResult a;

    @Override // X.InterfaceC643850P7c, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public AudioDiagnosisResult LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC643850P7c
    public InterfaceC643840P7b LLJLILLLLZIIL() {
        AudioDiagnosisLevel audioDiagnosisLevel = LIZ().diagnosis_level;
        if (audioDiagnosisLevel != null) {
            if (audioDiagnosisLevel == AudioDiagnosisLevel.AudioDiagnosisLevelNormal) {
                return C0P7X.LIZ(IAudioDiagnosisLevelEnumParam.AudioDiagnosisLevelNormal);
            }
            if (audioDiagnosisLevel == AudioDiagnosisLevel.AudioDiagnosisLevelLow) {
                return C0P7X.LIZ(IAudioDiagnosisLevelEnumParam.AudioDiagnosisLevelLow);
            }
            if (audioDiagnosisLevel == AudioDiagnosisLevel.AudioDiagnosisLevelHigh) {
                return C0P7X.LIZ(IAudioDiagnosisLevelEnumParam.AudioDiagnosisLevelHigh);
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC643850P7c
    public C0P8P LJLLI() {
        AudioDiagnosisReason audioDiagnosisReason = LIZ().diagnosis_reason;
        if (audioDiagnosisReason != null) {
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonNoAbnormality) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonNoAbnormality);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonCaptureMutedData) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonCaptureMutedData);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonCaptureFrameRateError) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonCaptureFrameRateError);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonPlaybackFrameRateError) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonPlaybackFrameRateError);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonPermissionDenied) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonPermissionDenied);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonAndroidDeviceOccupied) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonAndroidDeviceOccupied);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonSpeakerSystemMuted) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonSpeakerSystemMuted);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonLowSpeakerSystemVolume) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonLowSpeakerSystemVolume);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonLowCaptureLevel) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonLowCaptureLevel);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonHighAecSuppression) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonHighAecSuppression);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonHighMediaPlayerLevel) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonHighMediaPlayerLevel);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonCaptureDeviceNotStart) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonCaptureDeviceNotStart);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonLowCaptureVolume) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonLowCaptureVolume);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonCaptureFrameRateZero) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonCaptureFrameRateZero);
            }
            if (audioDiagnosisReason == AudioDiagnosisReason.AudioDiagnosisReasonPlaybackFrameRateZero) {
                return C0P8O.LIZ(IAudioDiagnosisReasonEnumParam.AudioDiagnosisReasonPlaybackFrameRateZero);
            }
            return null;
        }
        return null;
    }

    public C0P8K(AudioDiagnosisResult real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }
}
