package X;

/* renamed from: X.0V5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796200V5b {
    public static volatile C796200V5b LJ;
    public static final Object LJFF = new Object();
    public InterfaceC796220V5d LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public static C796200V5b LIZ() {
        if (LJ == null) {
            synchronized (C796200V5b.class) {
                if (LJ == null) {
                    LJ = new C796200V5b();
                }
            }
        }
        return LJ;
    }

    public final void LIZIZ(int i) {
        synchronized (LJFF) {
            InterfaceC796220V5d interfaceC796220V5d = this.LIZ;
            if (interfaceC796220V5d != null) {
                ((C796210V5c) interfaceC796220V5d).LIZ.LIZJ(Integer.valueOf(i));
                this.LIZ = null;
            }
        }
    }
}
