package X;

/* renamed from: X.158f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205126158f implements InterfaceC1866310yYc, InterfaceC205127158g {
    public final /* synthetic */ InterfaceC205127158g LIZ;
    public final /* synthetic */ InterfaceC205127158g LIZIZ;

    @Override // X.InterfaceC205127158g
    public final void LIZIZ(C205128158h c205128158h) {
        this.LIZ.LIZIZ(c205128158h);
    }

    @Override // X.InterfaceC1866310yYc
    public final void register() {
        this.LIZ.register();
    }

    @Override // X.InterfaceC1866310yYc
    public final void unBindView() {
        this.LIZ.unBindView();
    }

    @Override // X.InterfaceC1866310yYc
    public final void unRegister() {
        this.LIZ.unRegister();
    }

    public C205126158f(InterfaceC205127158g interfaceC205127158g) {
        this.LIZIZ = interfaceC205127158g;
        this.LIZ = interfaceC205127158g;
    }

    @Override // X.InterfaceC1866310yYc
    public final void LIZ(C1866300yYb c1866300yYb) {
        C205128158h c205128158h;
        InterfaceC205127158g interfaceC205127158g = this.LIZIZ;
        if (c1866300yYb != null) {
            c205128158h = new C205128158h(c1866300yYb);
        } else {
            c205128158h = null;
        }
        interfaceC205127158g.LIZIZ(c205128158h);
    }
}
