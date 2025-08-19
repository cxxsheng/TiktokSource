package X;

/* renamed from: X.1BU2, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BU2 implements InterfaceC202449143g {
    public final InterfaceC202449143g LIZ;
    public final InterfaceC202449143g LIZIZ;
    public InterfaceC202449143g LIZJ;

    @Override // X.InterfaceC202449143g
    public final void onRefreshFinish() {
        InterfaceC202449143g interfaceC202449143g = this.LIZJ;
        if (interfaceC202449143g != null) {
            interfaceC202449143g.onRefreshFinish();
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshStartManually() {
        InterfaceC202449143g interfaceC202449143g = this.LIZJ;
        if (interfaceC202449143g != null) {
            interfaceC202449143g.onRefreshStartManually();
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndRefresh() {
        InterfaceC202449143g interfaceC202449143g = this.LIZJ;
        if (interfaceC202449143g != null) {
            interfaceC202449143g.onReleaseAndRefresh();
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndScrollBack() {
        InterfaceC202449143g interfaceC202449143g = this.LIZJ;
        if (interfaceC202449143g != null) {
            interfaceC202449143g.onReleaseAndScrollBack();
        }
    }

    @Override // X.InterfaceC202449143g
    public final void LIZ(boolean z) {
        InterfaceC202449143g interfaceC202449143g = this.LIZJ;
        if (interfaceC202449143g != null) {
            interfaceC202449143g.LIZ(z);
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onOverScroll(float f, float f2) {
        InterfaceC202449143g interfaceC202449143g = this.LIZJ;
        if (interfaceC202449143g != null) {
            interfaceC202449143g.onOverScroll(f, f2);
        }
    }

    public C1BU2(C14GR c14gr, C14GN c14gn) {
        this.LIZ = c14gr;
        this.LIZIZ = c14gn;
        this.LIZJ = c14gr;
    }
}
