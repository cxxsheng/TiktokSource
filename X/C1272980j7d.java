package X;

/* renamed from: X.0j7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272980j7d extends C1273000j7f {
    public static boolean LIZJ;
    public static C1272980j7d LIZLLL;

    public C1272980j7d() {
        super(null);
    }

    public static C1272980j7d LIZ() {
        if (LIZLLL == null) {
            LIZLLL = new C1272980j7d();
        }
        return LIZLLL;
    }

    public static void LIZIZ(int i) {
        C1272980j7d c1272980j7dLIZ = LIZ();
        c1272980j7dLIZ.LIZIZ = (1 << (i - 1)) | c1272980j7dLIZ.LIZIZ;
    }
}
