package Y;

import X.C1844520xzT;
import X.C1845010y0G;
import X.C1845030y0I;
import X.C1845040y0J;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes31.dex */
public class ACallableS28S0110000_36 implements Callable {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS28S0110000_36 r10) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS28S0110000_36.call$0(Y.ACallableS28S0110000_36):java.lang.Object");
    }

    public static final Object call$1(ACallableS28S0110000_36 aCallableS28S0110000_36) {
        List mutableList;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        List list = (List) aCallableS28S0110000_36.l0;
        if (list != null) {
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList4.add(C1844520xzT.LIZ((IMContact) it.next()));
            }
            boolean z = aCallableS28S0110000_36.z1;
            ArrayList arrayList5 = new ArrayList();
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                C1845030y0I c1845030y0I = (C1845030y0I) next;
                if (!z || (c1845030y0I != null && c1845030y0I.LIZJ() == 2)) {
                    arrayList5.add(next);
                }
            }
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList5);
            if (listFilterNotNull != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull)) != null && !mutableList.isEmpty()) {
                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                Iterator it3 = mutableList.iterator();
                while (it3.hasNext()) {
                    arrayList6.add(((C1845030y0I) it3.next()).LJ());
                }
                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                Iterator it4 = mutableList.iterator();
                while (it4.hasNext()) {
                    arrayList7.add(((C1845030y0I) it4.next()).LIZLLL());
                }
                ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                Iterator it5 = mutableList.iterator();
                while (it5.hasNext()) {
                    arrayList8.add(((C1845030y0I) it5.next()).LIZIZ());
                }
                List<C1845040y0J> listLIZLLL = C1845010y0G.LIZLLL(Boolean.valueOf(aCallableS28S0110000_36.z1));
                if (listLIZLLL != null) {
                    for (C1845040y0J c1845040y0J : listLIZLLL) {
                        String strLJ = c1845040y0J.LJ();
                        String strLIZJ = c1845040y0J.LIZJ();
                        String strLIZ = c1845040y0J.LIZ();
                        if ((strLJ != null && arrayList6.contains(strLJ)) || ((strLIZJ != null && arrayList7.contains(strLIZJ)) || (strLIZ != null && arrayList8.contains(strLIZ)))) {
                            long j = 1000;
                            if (!DateUtils.LJI(System.currentTimeMillis(), c1845040y0J.LIZIZ() * j)) {
                                c1845040y0J.LJIIIZ(c1845040y0J.LIZLLL() + 1);
                            }
                            c1845040y0J.LJII(System.currentTimeMillis() / j);
                        }
                    }
                }
                List listSortedWith = null;
                if (listLIZLLL != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
                    Iterator<T> it6 = listLIZLLL.iterator();
                    while (it6.hasNext()) {
                        arrayList.add(((C1845040y0J) it6.next()).LJ());
                    }
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
                    Iterator<T> it7 = listLIZLLL.iterator();
                    while (it7.hasNext()) {
                        arrayList2.add(((C1845040y0J) it7.next()).LIZJ());
                    }
                    arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
                    Iterator<T> it8 = listLIZLLL.iterator();
                    while (it8.hasNext()) {
                        arrayList3.add(((C1845040y0J) it8.next()).LIZ());
                    }
                } else {
                    arrayList = null;
                    arrayList2 = null;
                    arrayList3 = null;
                }
                ArrayList arrayList9 = new ArrayList();
                for (Object obj : mutableList) {
                    C1845030y0I c1845030y0I2 = (C1845030y0I) obj;
                    if (c1845030y0I2.LJ() == null || arrayList == null || !arrayList.contains(c1845030y0I2.LJ())) {
                        if (c1845030y0I2.LIZLLL() == null || arrayList2 == null || !arrayList2.contains(c1845030y0I2.LIZLLL())) {
                            if (c1845030y0I2.LIZIZ() == null || arrayList3 == null || !arrayList3.contains(c1845030y0I2.LIZIZ())) {
                                arrayList9.add(obj);
                            }
                        }
                    }
                }
                Iterator it9 = arrayList9.iterator();
                while (it9.hasNext()) {
                    C1845030y0I c1845030y0I3 = (C1845030y0I) it9.next();
                    if (listLIZLLL != null) {
                        C1845040y0J c1845040y0J2 = new C1845040y0J();
                        if (c1845030y0I3.LIZJ() == 1) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        c1845040y0J2.LJI(i);
                        c1845040y0J2.LJII(System.currentTimeMillis() / 1000);
                        c1845040y0J2.LJIIIZ(1);
                        c1845040y0J2.LJFF(c1845030y0I3.LIZIZ());
                        c1845040y0J2.LJIIJ(c1845030y0I3.LJ());
                        c1845040y0J2.LJIIIIZZ(c1845030y0I3.LIZLLL());
                        listLIZLLL.add(c1845040y0J2);
                    }
                }
                if (listLIZLLL != null) {
                    listSortedWith = CollectionsKt___CollectionsKt.sortedWith(listLIZLLL, new AComparatorS806S0100000_25(new AComparatorS78S0000000_25(66), 1));
                }
                C1845010y0G.LJIIIIZZ(Boolean.valueOf(aCallableS28S0110000_36.z1), listSortedWith);
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS28S0110000_36(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
