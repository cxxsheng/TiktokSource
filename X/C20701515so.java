package X;

import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;

/* renamed from: X.15so, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20701515so extends C20702515sy<C20678615p7, InterfaceC20701615sp> implements InterfaceC410620Fwf {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC410620Fwf
    public final void onSuccess() {
        V v = this.b;
        if (v != 0) {
            M m2 = this.a;
            if (((C0G8J) m2).b == 0) {
                ((InterfaceC20701615sp) v).getQRCodeFailed(new Exception());
            } else {
                ((InterfaceC20701615sp) v).onGetQRCodeInfoSuccess((QRCodeInfo) ((C0G8J) m2).b);
            }
        }
    }

    @Override // X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        V v = this.b;
        if (v != 0) {
            ((InterfaceC20701615sp) v).getQRCodeFailed(exc);
        }
    }

    public C20701515so(C20678615p7 c20678615p7, InterfaceC20701615sp interfaceC20701615sp) {
        super(c20678615p7, interfaceC20701615sp);
        c20678615p7.LIZ(this);
    }
}
