package X;

import org.commonmark.node.ListItem;

/* renamed from: X.1FzP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2329041FzP extends AbstractC2328741Fyv {
    public final AbstractC2328601Fyh LIZ;
    public boolean LIZIZ;
    public int LIZJ;

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final boolean isContainer() {
        return true;
    }

    @Override // X.InterfaceC2329071FzS
    public final AbstractC2328551Fyc LJ() {
        return this.LIZ;
    }

    public C2329041FzP(AbstractC2328601Fyh abstractC2328601Fyh) {
        this.LIZ = abstractC2328601Fyh;
    }

    @Override // X.InterfaceC2329071FzS
    public C2329171Fzc LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn) {
        C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
        if (c2328811Fz2.LJII) {
            this.LIZIZ = true;
            this.LIZJ = 0;
        } else if (this.LIZIZ) {
            this.LIZJ++;
        }
        return C2329171Fzc.LIZ(c2328811Fz2.LIZIZ);
    }

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final boolean LIZLLL(AbstractC2328551Fyc abstractC2328551Fyc) {
        if (!(abstractC2328551Fyc instanceof ListItem)) {
            return false;
        }
        if (this.LIZIZ && this.LIZJ == 1) {
            this.LIZ.LIZLLL = false;
            this.LIZIZ = false;
        }
        return true;
    }
}
