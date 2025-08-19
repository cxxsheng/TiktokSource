package X;

/* renamed from: X.1GBE, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GBE {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public Integer LIZLLL;
    public C0WAR LJ;
    public Throwable LJFF;
    public InterfaceC1508420pFN<C0WAR> LJI;
    public InterfaceC1508420pFN<Throwable> LJII;
    public C1FSC LJIIIIZZ;

    public final C1FSC LIZ(C1GBT c1gbt, C1GBU c1gbu) {
        boolean z;
        C1FSC c1fsc;
        synchronized (this) {
            C0WAR c0war = this.LJ;
            if (c0war != null) {
                c1gbt.accept(c0war);
                z = true;
            } else {
                z = false;
            }
            Throwable th = this.LJFF;
            if (th != null) {
                c1gbu.accept(th);
            } else if (!z) {
                this.LJI = c1gbt;
                this.LJII = c1gbu;
            }
            c1fsc = this.LJIIIIZZ;
        }
        return c1fsc;
    }
}
