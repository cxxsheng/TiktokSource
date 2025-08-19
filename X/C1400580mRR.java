package X;

/* renamed from: X.0mRR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400580mRR {
    public static InterfaceC1400570mRQ LIZIZ(InterfaceC1400590mRS interfaceC1400590mRS) {
        return interfaceC1400590mRS.LJIILLIIL(interfaceC1400590mRS.getWidth(), interfaceC1400590mRS.getHeight());
    }

    public static InterfaceC1400570mRQ LIZ(int i, int i2) {
        if (i != 0 && i2 != 0) {
            float f = i / i2;
            C1400550mRO c1400550mRO = C1400550mRO.LIZ;
            if (f != 1.0f) {
                C1400560mRP c1400560mRP = C1400560mRP.LIZ;
                if (f != 0.75f) {
                    C1400540mRN c1400540mRN = C1400540mRN.LIZ;
                    if (f != 0.5625f) {
                        return new C1400530mRM(f);
                    }
                    return c1400540mRN;
                }
                return c1400560mRP;
            }
            return c1400550mRO;
        }
        return C1400550mRO.LIZ;
    }
}
