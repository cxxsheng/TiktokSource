package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: X.1HpV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373861HpV extends AbstractC2374021Hpl {
    public final TreeMap<C2372761Hnj, C2373791HpO> LJFF;
    public ArrayList<C2373791HpO> LJI;

    @Override // X.AbstractC2373941Hpd
    public final Collection<? extends AbstractC2374541Hqb> LIZJ() {
        ArrayList<C2373791HpO> arrayList = this.LJI;
        if (arrayList != null) {
            return arrayList;
        }
        return this.LJFF.values();
    }

    @Override // X.AbstractC2374021Hpl
    public final void LJIIJ() {
        int size = this.LJFF.size();
        this.LJI = new ArrayList<>(size);
        Iterator<C2372761Hnj> it = this.LJFF.keySet().iterator();
        int iLJIIJJI = 0;
        while (it.hasNext()) {
            iLJIIJJI = LJIIJJI(it.next(), iLJIIJJI, size - iLJIIJJI);
        }
    }

    public C2373861HpV(C2373841HpT c2373841HpT) {
        super("class_defs", c2373841HpT, 4);
        this.LJFF = new TreeMap<>();
        this.LJI = null;
    }

    public final int LJIIJJI(C2372761Hnj c2372761Hnj, int i, int i2) {
        InterfaceC2373251HoW interfaceC2373251HoW;
        C2373791HpO c2373791HpO = this.LJFF.get(c2372761Hnj);
        if (c2373791HpO != null) {
            if (c2373791HpO.a < 0) {
                if (i2 >= 0) {
                    int i3 = i2 - 1;
                    C2372771Hnk c2372771Hnk = c2373791HpO.d;
                    if (c2372771Hnk != null) {
                        i = LJIIJJI(c2372771Hnk.a, i, i3);
                    }
                    C2373891HpY c2373891HpY = c2373791HpO.e;
                    if (c2373891HpY == null) {
                        interfaceC2373251HoW = C2374481HqV.c;
                    } else {
                        interfaceC2373251HoW = c2373891HpY.e;
                    }
                    int length = ((C2372961Ho3) interfaceC2373251HoW).b.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        i = LJIIJJI(interfaceC2373251HoW.getType(i4), i, i3);
                    }
                    c2373791HpO.LJII(i);
                    this.LJI.add(c2373791HpO);
                    return i + 1;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("class circularity with ");
                sb.append(c2372761Hnj);
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }
        return i;
    }
}
