package X;

import com.ss.avframework.engine.AudioDiagnosisLevel;

/* renamed from: X.0P7Y, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P7Y implements InterfaceC643840P7b {
    public static final C0P7Y b = new C0P7Y(AudioDiagnosisLevel.AudioDiagnosisLevelNormal);
    public static final C0P7Y c = new C0P7Y(AudioDiagnosisLevel.AudioDiagnosisLevelLow);
    public static final C0P7Y d = new C0P7Y(AudioDiagnosisLevel.AudioDiagnosisLevelHigh);
    public final AudioDiagnosisLevel a;

    @Override // X.InterfaceC643840P7b, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public AudioDiagnosisLevel LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC643840P7b
    public int getValue() {
        return LIZ().value();
    }

    public C0P7Y(AudioDiagnosisLevel audioDiagnosisLevel) {
        this.a = audioDiagnosisLevel;
    }
}
