package com.android.dx.dex.file;

import X.AbstractC2373921Hpb;
import X.AbstractC2373941Hpd;
import X.AbstractC2374541Hqb;
import X.C2373391Hok;
import X.C2373841HpT;
import X.C2374521HqZ;
import Y.AComparatorS100S0000000_52;
import com.android.dex.util.ExceptionWithContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes49.dex */
public final class MixedItemSection extends AbstractC2373941Hpd {
    public static final AComparatorS100S0000000_52 LJIIIZ = new AComparatorS100S0000000_52(2);
    public final ArrayList<AbstractC2373921Hpb> LJFF;
    public final HashMap<AbstractC2373921Hpb, AbstractC2373921Hpb> LJI;
    public final SortType LJII;
    public int LJIIIIZZ;

    public enum SortType {
        NONE,
        TYPE,
        INSTANCE
    }

    @Override // X.AbstractC2373941Hpd
    public final Collection<? extends AbstractC2374541Hqb> LIZJ() {
        return this.LJFF;
    }

    @Override // X.AbstractC2373941Hpd
    public final int LJII() {
        LJFF();
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC2373941Hpd
    public final void LJ() {
        C2373841HpT c2373841HpT = this.LIZIZ;
        int i = 0;
        while (true) {
            int size = this.LJFF.size();
            if (i >= size) {
                return;
            }
            while (i < size) {
                this.LJFF.get(i).LIZIZ(c2373841HpT);
                i++;
            }
        }
    }

    public final void LJIIL() {
        LJFF();
        int i = C2374521HqZ.LIZ[this.LJII.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Collections.sort(this.LJFF, LJIIIZ);
            }
        } else {
            Collections.sort(this.LJFF);
        }
        int size = this.LJFF.size();
        int iLIZLLL = 0;
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC2373921Hpb abstractC2373921Hpb = this.LJFF.get(i2);
            try {
                int iLJIIIIZZ = abstractC2373921Hpb.LJIIIIZZ(this, iLIZLLL);
                if (iLJIIIIZZ >= iLIZLLL) {
                    iLIZLLL = abstractC2373921Hpb.LIZLLL() + iLJIIIIZZ;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bogus place() result for ");
                    sb.append(abstractC2373921Hpb);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            } catch (RuntimeException e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("...while placing ");
                sb2.append(abstractC2373921Hpb);
                throw ExceptionWithContext.withContext(e, StringBuilderCache.release(sb2));
            }
        }
        this.LJIIIIZZ = iLIZLLL;
    }

    @Override // X.AbstractC2373941Hpd
    public final int LIZ(AbstractC2374541Hqb abstractC2374541Hqb) {
        return ((AbstractC2373921Hpb) abstractC2374541Hqb).LJI();
    }

    public final void LJIIJ(AbstractC2373921Hpb abstractC2373921Hpb) {
        LJI();
        try {
            if (abstractC2373921Hpb.a <= this.LIZJ) {
                this.LJFF.add(abstractC2373921Hpb);
                return;
            }
            throw new IllegalArgumentException("incompatible item alignment");
        } catch (NullPointerException unused) {
            throw new NullPointerException("item == null");
        }
    }

    public final synchronized <T extends AbstractC2373921Hpb> T LJIIJJI(T t2) {
        LJI();
        T t3 = (T) this.LJI.get(t2);
        if (t3 != null) {
            return t3;
        }
        LJIIJ(t2);
        this.LJI.put(t2, t2);
        return t2;
    }

    @Override // X.AbstractC2373941Hpd
    public final void LJIIIZ(C2373391Hok c2373391Hok) {
        boolean zLIZLLL = c2373391Hok.LIZLLL();
        C2373841HpT c2373841HpT = this.LIZIZ;
        Iterator<AbstractC2373921Hpb> it = this.LJFF.iterator();
        int iLIZLLL = 0;
        boolean z = true;
        while (it.hasNext()) {
            AbstractC2373921Hpb next = it.next();
            if (zLIZLLL) {
                if (z) {
                    z = false;
                } else {
                    c2373391Hok.LIZIZ(0, "\n");
                }
            }
            int i = next.a - 1;
            int i2 = (~i) & (iLIZLLL + i);
            if (iLIZLLL != i2) {
                c2373391Hok.LJIILJJIL(i2 - iLIZLLL);
                iLIZLLL = i2;
            }
            next.LJ(c2373841HpT, c2373391Hok);
            iLIZLLL += next.LIZLLL();
        }
        if (iLIZLLL == this.LJIIIIZZ) {
        } else {
            throw new RuntimeException("output size mismatch");
        }
    }

    public MixedItemSection(String str, C2373841HpT c2373841HpT, int i, SortType sortType) {
        super(str, c2373841HpT, i);
        this.LJFF = new ArrayList<>(100);
        this.LJI = new HashMap<>(100);
        this.LJII = sortType;
        this.LJIIIIZZ = -1;
    }
}
