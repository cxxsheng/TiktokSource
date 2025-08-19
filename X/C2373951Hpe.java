package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: X.1Hpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373951Hpe extends AbstractC2374021Hpl {
    public final TreeMap<C2372681Hnb, C2373531Hoy> LJFF;

    @Override // X.AbstractC2373941Hpd
    public final Collection<? extends AbstractC2374541Hqb> LIZJ() {
        return this.LJFF.values();
    }

    @Override // X.AbstractC2374021Hpl
    public final void LJIIJ() {
        Iterator<C2373531Hoy> it = this.LJFF.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next().LJII(i);
            i++;
        }
    }

    public C2373951Hpe(C2373841HpT c2373841HpT) {
        super("string_ids", c2373841HpT, 4);
        this.LJFF = new TreeMap<>();
    }

    public final int LJIIJJI(C2372681Hnb c2372681Hnb) {
        if (c2372681Hnb != null) {
            LJFF();
            C2373531Hoy c2373531Hoy = this.LJFF.get(c2372681Hnb);
            if (c2373531Hoy != null) {
                return c2373531Hoy.LJFF();
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("string == null");
    }

    public final void LJIIL(C2372681Hnb c2372681Hnb) {
        C2373531Hoy c2373531Hoy = new C2373531Hoy(c2372681Hnb);
        synchronized (this) {
            LJI();
            C2372681Hnb c2372681Hnb2 = c2373531Hoy.b;
            if (this.LJFF.get(c2372681Hnb2) != null) {
                return;
            }
            this.LJFF.put(c2372681Hnb2, c2373531Hoy);
        }
    }
}
