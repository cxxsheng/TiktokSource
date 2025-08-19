package X;

/* renamed from: X.0j2Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269750j2Q {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;

    public static void LIZ(boolean z) {
        if (z && !LIZIZ) {
            LIZIZ = true;
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LJIL.LIZ.add(new InterfaceC1259980imf() { // from class: X.0j2R
                @Override // X.InterfaceC1259980imf
                public final boolean LIZ() {
                    if (!C1269750j2Q.LIZ && C1269750j2Q.LIZIZ) {
                        return false;
                    }
                    return true;
                }
            });
            return;
        }
        if (LIZ) {
            return;
        }
        LIZ = true;
    }
}
