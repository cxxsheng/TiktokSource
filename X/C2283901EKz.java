package X;

/* renamed from: X.1EKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283901EKz implements InterfaceC1303000ju3 {
    public static volatile C2283901EKz a;

    @Override // X.InterfaceC1303000ju3
    public final void LJIILIIL() {
        C07F3.LIZLLL().LIZ();
    }

    @Override // X.InterfaceC1303000ju3
    public final void remove() {
        C07F3.LIZLLL().LJFF();
    }

    @Override // X.InterfaceC1303000ju3
    public final boolean isDialogShowing() {
        C07F3.LIZLLL().getClass();
        return C07F3.LJ();
    }

    public static InterfaceC1303000ju3 LIZIZ() {
        if (a == null) {
            synchronized (C2283901EKz.class) {
                if (a == null) {
                    a = new C2283901EKz();
                }
            }
        }
        return a;
    }
}
