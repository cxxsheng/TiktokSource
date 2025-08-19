package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: X.1HpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373871HpW extends AbstractC2374021Hpl {
    public final TreeMap<C2372761Hnj, C2374001Hpj> LJFF;

    @Override // X.AbstractC2373941Hpd
    public final Collection<? extends AbstractC2374541Hqb> LIZJ() {
        return this.LJFF.values();
    }

    @Override // X.AbstractC2374021Hpl
    public final void LJIIJ() {
        Iterator<? extends AbstractC2374541Hqb> it = LIZJ().iterator();
        int i = 0;
        while (it.hasNext()) {
            ((AbstractC2374371HqK) it.next()).LJII(i);
            i++;
        }
    }

    public C2373871HpW(C2373841HpT c2373841HpT) {
        super("type_ids", c2373841HpT, 4);
        this.LJFF = new TreeMap<>();
    }

    public final int LJIIJJI(C2372771Hnk c2372771Hnk) {
        if (c2372771Hnk != null) {
            return LJIIL(c2372771Hnk.a);
        }
        throw new NullPointerException("type == null");
    }

    public final int LJIIL(C2372761Hnj c2372761Hnj) {
        if (c2372761Hnj != null) {
            LJFF();
            C2374001Hpj c2374001Hpj = this.LJFF.get(c2372761Hnj);
            if (c2374001Hpj != null) {
                return c2374001Hpj.LJFF();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not found: ");
            sb.append(c2372761Hnj);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        throw new NullPointerException("type == null");
    }

    public final synchronized void LJIILIIL(C2372771Hnk c2372771Hnk) {
        if (c2372771Hnk != null) {
            LJI();
            C2372761Hnj c2372761Hnj = c2372771Hnk.a;
            if (this.LJFF.get(c2372761Hnj) == null) {
                this.LJFF.put(c2372761Hnj, new C2374001Hpj(c2372771Hnk));
            }
        } else {
            throw new NullPointerException("type == null");
        }
    }

    public final synchronized void LJIILJJIL(C2372761Hnj c2372761Hnj) {
        if (c2372761Hnj != null) {
            LJI();
            if (this.LJFF.get(c2372761Hnj) == null) {
                this.LJFF.put(c2372761Hnj, new C2374001Hpj(new C2372771Hnk(c2372761Hnj)));
            }
        } else {
            throw new NullPointerException("type == null");
        }
    }
}
