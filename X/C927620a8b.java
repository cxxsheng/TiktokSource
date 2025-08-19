package X;

/* renamed from: X.0a8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927620a8b implements InterfaceC927750a8o {
    public static C927620a8b LIZJ;
    public static long LIZLLL;
    public InterfaceC1968007gZ LIZ;
    public boolean LIZIZ;

    public final void LIZJ() {
        InterfaceC1968007gZ interfaceC1968007gZ = this.LIZ;
        if (interfaceC1968007gZ != null) {
            interfaceC1968007gZ.LIZIZ();
        }
    }

    public static C927620a8b LIZ() {
        if (LIZJ == null) {
            synchronized (C927620a8b.class) {
                if (LIZJ == null) {
                    LIZJ = new C927620a8b();
                }
            }
        }
        return LIZJ;
    }

    public final void LIZIZ(InterfaceC1968007gZ interfaceC1968007gZ) {
        this.LIZIZ = false;
        this.LIZ = interfaceC1968007gZ;
    }
}
