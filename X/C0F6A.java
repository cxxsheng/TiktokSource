package X;

/* renamed from: X.0F6A, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F6A extends C0FK7 implements InterfaceC390440FCl {
    public InterfaceC387330F0m n;

    public C0F6A(InterfaceC387330F0m interfaceC387330F0m) {
        this.n = interfaceC387330F0m;
    }

    @Override // X.InterfaceC390440FCl
    public final Object LJJIJLIJ(InterfaceC371120Ea3 interfaceC371120Ea3, Object obj) {
        C0F6Q c0f6q;
        if (!(obj instanceof C0F6Q) || (c0f6q = (C0F6Q) obj) == null) {
            c0f6q = new C0F6Q(0);
        }
        int i = C0F7C.LIZ;
        c0f6q.LIZJ = new C0F64(this.n);
        return c0f6q;
    }
}
