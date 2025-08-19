package X;

/* renamed from: X.0nro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1455370nro implements InterfaceC1455360nrn {
    public final /* synthetic */ InterfaceC1455380nrp LIZ;

    @Override // X.InterfaceC1455360nrn
    public final void onSuccess() {
        InterfaceC1455380nrp interfaceC1455380nrp = this.LIZ;
        if (interfaceC1455380nrp != null) {
            interfaceC1455380nrp.onSuccess();
        }
    }

    public C1455370nro(InterfaceC1455380nrp interfaceC1455380nrp) {
        this.LIZ = interfaceC1455380nrp;
    }

    @Override // X.InterfaceC1455360nrn
    public final void onFailure(Exception exc) {
        InterfaceC1455380nrp interfaceC1455380nrp = this.LIZ;
        if (interfaceC1455380nrp != null) {
            interfaceC1455380nrp.onFailure(exc);
        }
    }
}
