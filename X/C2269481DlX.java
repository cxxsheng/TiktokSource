package X;

/* renamed from: X.1DlX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269481DlX implements InterfaceC1420540mxd {
    public static volatile C2269481DlX a;

    public static InterfaceC1420540mxd LIZIZ() {
        if (a == null) {
            synchronized (C2269481DlX.class) {
                if (a == null) {
                    a = new C2269481DlX();
                }
            }
        }
        return a;
    }

    @Override // X.InterfaceC1420540mxd
    public final void e(String str, String str2) {
        C1EWD.LIZJ(6, str, str2);
    }

    @Override // X.InterfaceC1420540mxd
    public final void i(String str, String str2) {
        C1EWD.LIZJ(4, str, str2);
    }

    @Override // X.InterfaceC1420540mxd
    public final void w(String str, String str2) {
        C1EWD.LIZJ(5, str, str2);
    }

    @Override // X.InterfaceC1420540mxd
    public final void e(String str, String str2, Throwable th) {
        C1EWD.LIZLLL(str, str2, th);
    }
}
