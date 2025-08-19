package X;

import X.InterfaceC1613920rzX;

/* renamed from: X.0ryo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1613470ryo<D, VH extends InterfaceC1613920rzX> implements InterfaceC1613460ryn<D, VH> {
    public final C1613480ryp LIZ = new C1613480ryp();
    public InterfaceC1613490ryq<D> LIZIZ;

    @Override // X.InterfaceC1613460ryn
    public final void h7() {
        InterfaceC1613490ryq<D> interfaceC1613490ryq = this.LIZIZ;
        if (interfaceC1613490ryq != null) {
            interfaceC1613490ryq.onChange();
        }
        this.LIZ.LIZ(null);
    }

    @Override // X.InterfaceC1613460ryn
    public final void v(InterfaceC1613490ryq<D> interfaceC1613490ryq) {
        this.LIZIZ = interfaceC1613490ryq;
    }
}
