package X;

import com.ss.avframework.engine.AudioDiagnosisType;

/* renamed from: X.0P7T, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P7T implements C0P7P {
    public static final C0P7T b = new C0P7T(AudioDiagnosisType.AudioDiagnosisTypeLoop);
    public static final C0P7T c = new C0P7T(AudioDiagnosisType.AudioDiagnosisTypeOneShot);
    public final AudioDiagnosisType a;

    @Override // X.C0P7P, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public AudioDiagnosisType LIZ() {
        return this.a;
    }

    public C0P7T(AudioDiagnosisType audioDiagnosisType) {
        this.a = audioDiagnosisType;
    }
}
