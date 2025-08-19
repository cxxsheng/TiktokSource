package X;

import com.ss.avframework.engine.AudioDiagnosisReason;

/* renamed from: X.0P8N, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P8N implements C0P8P {
    public static final C0P8N b = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonNoAbnormality);
    public static final C0P8N c = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonCaptureMutedData);
    public static final C0P8N d = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonCaptureFrameRateZero);
    public static final C0P8N e = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonPlaybackFrameRateZero);
    public static final C0P8N f = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonPermissionDenied);
    public static final C0P8N g = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonAndroidDeviceOccupied);
    public static final C0P8N h = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonSpeakerSystemMuted);
    public static final C0P8N i = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonLowSpeakerSystemVolume);
    public static final C0P8N j = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonLowCaptureLevel);
    public static final C0P8N k = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonHighAecSuppression);
    public static final C0P8N l = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonHighMediaPlayerLevel);

    /* renamed from: m, reason: collision with root package name */
    public static final C0P8N f1943m = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonCaptureDeviceNotStart);
    public static final C0P8N n = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonLowCaptureVolume);
    public static final C0P8N o = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonCaptureFrameRateError);
    public static final C0P8N p = new C0P8N(AudioDiagnosisReason.AudioDiagnosisReasonPlaybackFrameRateError);
    public final AudioDiagnosisReason a;

    @Override // X.C0P8P, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public AudioDiagnosisReason LIZ() {
        return this.a;
    }

    @Override // X.C0P8P
    public int getValue() {
        return LIZ().value();
    }

    public C0P8N(AudioDiagnosisReason audioDiagnosisReason) {
        this.a = audioDiagnosisReason;
    }
}
