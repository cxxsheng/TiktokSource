package X;

/* renamed from: X.0F6O, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F6O extends C0FK7 implements InterfaceC390440FCl {
    public float n;
    public boolean o;

    public C0F6O(float f, boolean z) {
        this.n = f;
        this.o = z;
    }

    @Override // X.InterfaceC390440FCl
    public final Object LJJIJLIJ(InterfaceC371120Ea3 interfaceC371120Ea3, Object obj) {
        C0F6Q c0f6q;
        if (!(obj instanceof C0F6Q) || (c0f6q = (C0F6Q) obj) == null) {
            c0f6q = new C0F6Q(0);
        }
        c0f6q.LIZ = this.n;
        c0f6q.LIZIZ = this.o;
        return c0f6q;
    }
}
