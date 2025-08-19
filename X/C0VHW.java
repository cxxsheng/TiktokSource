package X;

/* renamed from: X.0VHW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VHW {
    public static volatile C0VHW LIZIZ;
    public static final Object LIZJ = new Object();
    public InterfaceC799360VHf LIZ;

    public static C0VHW LIZ() {
        if (LIZIZ == null) {
            synchronized (C0VHW.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C0VHW();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZIZ(C799310VHa c799310VHa) {
        synchronized (LIZJ) {
            InterfaceC799360VHf interfaceC799360VHf = this.LIZ;
            if (interfaceC799360VHf != null) {
                ((C0VHS) interfaceC799360VHf).LIZ(c799310VHa);
                this.LIZ = null;
            }
        }
    }
}
