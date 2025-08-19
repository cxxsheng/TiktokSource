package X;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.1Hpl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2374021Hpl extends AbstractC2373941Hpd {
    public abstract void LJIIJ();

    @Override // X.AbstractC2373941Hpd
    public final void LJ() {
        C2373841HpT c2373841HpT = this.LIZIZ;
        LJIIJ();
        Iterator<? extends AbstractC2374541Hqb> it = LIZJ().iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(c2373841HpT);
        }
    }

    @Override // X.AbstractC2373941Hpd
    public final int LJII() {
        Collection<? extends AbstractC2374541Hqb> collectionLIZJ = LIZJ();
        int size = collectionLIZJ.size();
        if (size == 0) {
            return 0;
        }
        return size * collectionLIZJ.iterator().next().LIZLLL();
    }

    @Override // X.AbstractC2373941Hpd
    public final void LJIIIZ(C2373391Hok c2373391Hok) {
        C2373841HpT c2373841HpT = this.LIZIZ;
        int i = this.LIZJ;
        Iterator<? extends AbstractC2374541Hqb> it = LIZJ().iterator();
        while (it.hasNext()) {
            it.next().LJ(c2373841HpT, c2373391Hok);
            c2373391Hok.LIZ(i);
        }
    }

    @Override // X.AbstractC2373941Hpd
    public final int LIZ(AbstractC2374541Hqb abstractC2374541Hqb) {
        AbstractC2374371HqK abstractC2374371HqK = (AbstractC2374371HqK) abstractC2374541Hqb;
        int iLJFF = abstractC2374371HqK.LJFF() * abstractC2374371HqK.LIZLLL();
        if (iLJFF >= 0) {
            int i = this.LIZLLL;
            if (i >= 0) {
                return i + iLJFF;
            }
            throw new RuntimeException("fileOffset not yet set");
        }
        throw new IllegalArgumentException("relative < 0");
    }

    public AbstractC2374021Hpl(String str, C2373841HpT c2373841HpT, int i) {
        super(str, c2373841HpT, i);
    }
}
