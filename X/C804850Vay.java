package X;

/* renamed from: X.0Vay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804850Vay extends AbstractC804890Vb2 {
    public String LIZIZ;

    @Override // X.AbstractC804890Vb2
    public final String LJIILL() {
        return null;
    }

    public C804850Vay(InterfaceC804880Vb1 interfaceC804880Vb1) {
        super(interfaceC804880Vb1);
    }

    @Override // X.InterfaceC804870Vb0
    public final void LIZIZ(int i, C0VIV c0viv) {
        C0V1B c0v1b = new C0V1B();
        c0v1b.LJIIIIZZ = 2;
        c0v1b.LIZJ = "-2";
        c0v1b.LIZLLL = "not support operator";
        c0viv.LJ(c0v1b);
        LJIILLIIL("one_click_validate_token_response", "", "", i, c0viv);
    }

    @Override // X.InterfaceC804870Vb0
    public final void LIZ(int i, C0VIV c0viv) {
        if (c0viv != null) {
            C0V1B c0v1b = new C0V1B();
            c0v1b.LJIIIIZZ = 2;
            c0v1b.LIZJ = "-2";
            c0v1b.LIZLLL = "not support operator";
            c0viv.LJ(c0v1b);
        }
        LJIILLIIL("one_click_login_token_response", "", "", i, c0viv);
    }

    @Override // X.InterfaceC804870Vb0
    public final void LIZJ(String str, String str2, int i, C0VIV c0viv) {
        if (c0viv != null) {
            C0V1B c0v1b = new C0V1B();
            c0v1b.LJII = i;
            c0v1b.LJIIIIZZ = 1;
            c0v1b.LIZJ = "-2";
            c0v1b.LIZLLL = "not support operator";
            c0viv.LJ(c0v1b);
        }
        LJIILLIIL("one_click_number_request_response", str, str2, i, c0viv);
    }

    public final void LJIILLIIL(String str, String str2, String str3, int i, C0VIV c0viv) {
        LJIIJ(str, C0V1G.LIZIZ(LIZLLL(), false, "-2", "not support operator", 0L, null, this.LIZIZ, str2, str3, i, c0viv));
    }
}
