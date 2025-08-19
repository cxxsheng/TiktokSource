package X;

/* renamed from: X.12XI, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12XI extends C12XG<C12XJ> {
    public final int LJFF;
    public final int LJI;

    @Override // X.C12XG, X.InterfaceC2334201GIl
    public final InterfaceC2334201GIl LIZJ() {
        return new C12XI(this);
    }

    @Override // X.C12XG, X.InterfaceC2334201GIl
    public final void LIZ() {
        this.LJ = this.LJFF;
        ((C12XJ) this.LIZJ).c = this.LJI;
    }

    public C12XI(C12XI c12xi) {
        T t2 = c12xi.LIZJ;
        C12XJ c12xj = new C12XJ((C12XJ) t2, ((C12XJ) t2).c);
        int i = c12xi.LJ;
        super(c12xj, i, c12xi.LIZLLL);
        this.LJFF = i;
        this.LJI = ((C12XJ) c12xi.LIZJ).c;
    }

    public C12XI(C12XG<?> c12xg) {
        C12XJ c12xj = new C12XJ(c12xg.LIZJ);
        int i = c12xg.LJ;
        super(c12xj, i, c12xg.LIZLLL);
        this.LJFF = i;
        this.LJI = 0;
    }
}
