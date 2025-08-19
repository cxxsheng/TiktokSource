package X;

import org.commonmark.node.ListItem;
import org.commonmark.node.Paragraph;

/* renamed from: X.1FzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2328961FzH extends AbstractC2328741Fyv {
    public final ListItem LIZ = new ListItem();
    public final int LIZIZ;
    public boolean LIZJ;

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final boolean isContainer() {
        return true;
    }

    @Override // X.InterfaceC2329071FzS
    public final AbstractC2328551Fyc LJ() {
        return this.LIZ;
    }

    public C2328961FzH(int i) {
        this.LIZIZ = i;
    }

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final boolean LIZLLL(AbstractC2328551Fyc abstractC2328551Fyc) {
        if (this.LIZJ) {
            AbstractC2328551Fyc abstractC2328551Fyc2 = (AbstractC2328551Fyc) this.LIZ.LIZ;
            if (abstractC2328551Fyc2 instanceof AbstractC2328601Fyh) {
                ((AbstractC2328601Fyh) abstractC2328551Fyc2).LIZLLL = false;
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC2329071FzS
    public final C2329171Fzc LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn) {
        C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
        boolean z = false;
        if (c2328811Fz2.LJII) {
            if (this.LIZ.getFirstChild() == null) {
                return null;
            }
            AbstractC2328551Fyc abstractC2328551FycLJ = c2328811Fz2.LJII().LJ();
            if ((abstractC2328551FycLJ instanceof Paragraph) || (abstractC2328551FycLJ instanceof ListItem)) {
                z = true;
            }
            this.LIZJ = z;
            return C2329171Fzc.LIZ(c2328811Fz2.LJ);
        }
        int i = c2328811Fz2.LJI;
        int i2 = this.LIZIZ;
        if (i < i2) {
            return null;
        }
        return new C2329161Fzb(-1, c2328811Fz2.LIZJ + i2, false);
    }
}
