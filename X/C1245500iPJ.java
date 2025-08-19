package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.random.Random;
import kotlin.random.RandomKt;

/* renamed from: X.0iPJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1245500iPJ {
    public final C1245510iPK LIZ = new C1245510iPK(-1, null);
    public final Random LIZIZ;
    public final int LIZJ;
    public final List<Integer> LIZLLL;

    public final synchronized void LIZ(int i) {
        List<C1245510iPK> list;
        C1245510iPK c1245510iPK = this.LIZ;
        c1245510iPK.getClass();
        C1245510iPK c1245510iPKLIZIZ = C1245510iPK.LIZIZ(c1245510iPK, i);
        if (c1245510iPKLIZIZ != null) {
            C1245510iPK c1245510iPK2 = c1245510iPKLIZIZ.LIZJ;
            if (c1245510iPK2 != null && (list = c1245510iPK2.LIZLLL) != null && list.size() == 0 && !this.LIZLLL.contains(Integer.valueOf(c1245510iPKLIZIZ.LIZJ.LIZIZ))) {
                LIZ(c1245510iPKLIZIZ.LIZJ.LIZIZ);
            }
        }
    }

    public final int LIZIZ(C1245510iPK c1245510iPK) {
        Object next;
        List<C1245510iPK> list = c1245510iPK.LIZLLL;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                if ((!((C1245510iPK) it.next()).LJFF) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
            if (i > 1) {
                int iNextInt = this.LIZIZ.nextInt(i);
                int i2 = 0;
                for (C1245510iPK c1245510iPK2 : c1245510iPK.LIZLLL) {
                    if (!c1245510iPK2.LJFF) {
                        if (iNextInt == i2) {
                            c1245510iPK2.LJFF = true;
                            c1245510iPK2.LIZLLL = new LinkedList();
                            c1245510iPK.LJ -= c1245510iPK2.LJ + 1;
                            return c1245510iPK2.LJ + 1;
                        }
                        i2++;
                    }
                }
                return 0;
            }
        }
        Iterator<T> it2 = c1245510iPK.LIZLLL.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (!((C1245510iPK) next).LJFF) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1245510iPK c1245510iPK3 = (C1245510iPK) next;
        if (c1245510iPK3 == null) {
            return 0;
        }
        int iLIZIZ = LIZIZ(c1245510iPK3);
        c1245510iPK.LJ -= iLIZIZ;
        return iLIZIZ;
    }

    public C1245500iPJ(int i, List<Integer> list) {
        this.LIZJ = i;
        this.LIZLLL = list;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZIZ = RandomKt.Random((int) (jCurrentTimeMillis ^ (jCurrentTimeMillis >>> 32)));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            this.LIZ.LIZ(((Number) it.next()).intValue()).LIZ = true;
        }
    }
}
