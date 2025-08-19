package X;

/* renamed from: X.0wgP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class BinderC1794260wgP extends AbstractBinderC1794210wgK {
    public final /* synthetic */ C1794270wgQ a;

    public BinderC1794260wgP(C1794270wgQ c1794270wgQ) {
        this.a = c1794270wgQ;
    }

    @Override // X.InterfaceC1794240wgN
    public final void onFail(String str) {
        InterfaceC1794240wgN interfaceC1794240wgN = this.a.LIZIZ;
        if (interfaceC1794240wgN != null) {
            interfaceC1794240wgN.onFail(str);
        }
    }

    @Override // X.InterfaceC1794240wgN
    public final void onSuccess(String str) {
        InterfaceC1794240wgN interfaceC1794240wgN = this.a.LIZIZ;
        if (interfaceC1794240wgN != null) {
            interfaceC1794240wgN.onSuccess(str);
        }
    }
}
