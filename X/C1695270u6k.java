package X;

/* renamed from: X.0u6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695270u6k extends AbstractC1695230u6g {
    public final C1695330u6q LIZIZ;

    @Override // X.AbstractC1694160u4x, X.InterfaceC1694180u4z
    public final String description() {
        return "iap";
    }

    @Override // X.InterfaceC1694180u4z
    public final String LIZIZ() {
        return LJ(this.LIZIZ);
    }

    @Override // X.InterfaceC1694180u4z
    public final String LIZ() {
        boolean z;
        C1695380u6v c1695380u6v;
        C1695480u75 c1695480u75;
        C1695240u6h c1695240u6h;
        C1695360u6t c1695360u6t;
        C1695330u6q c1695330u6q = this.LIZIZ;
        if (c1695330u6q != null && (c1695480u75 = c1695330u6q.LJIIIZ) != null && (c1695240u6h = c1695480u75.LJFF) != null && (c1695360u6t = c1695240u6h.LIZ) != null && c1695360u6t.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "success";
        }
        if (c1695330u6q != null && c1695330u6q.LJII != null) {
            if (c1695330u6q != null && (c1695380u6v = c1695330u6q.LJII) != null && c1695380u6v.LIZ) {
                return "success";
            }
            return "lock";
        }
        return "";
    }

    public C1695270u6k(C1695330u6q c1695330u6q, InterfaceC1694180u4z interfaceC1694180u4z) {
        super(interfaceC1694180u4z);
        this.LIZIZ = c1695330u6q;
    }
}
