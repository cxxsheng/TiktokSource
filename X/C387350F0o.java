package X;

import Y.AComparatorS793S0100000_8;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0F0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387350F0o {
    public C0F2N LIZIZ;
    public int LIZJ;
    public final Map<Object, C387340F0n> LIZ = new LinkedHashMap();
    public final LinkedHashSet<Object> LIZLLL = new LinkedHashSet<>();
    public final List<C387310F0k> LJ = new ArrayList();
    public final List<C387310F0k> LJFF = new ArrayList();
    public final List<C387310F0k> LJI = new ArrayList();
    public final List<C387310F0k> LJII = new ArrayList();

    public final void LIZJ(C387310F0k c387310F0k) {
        LazyLayoutAnimation[] lazyLayoutAnimationArr = ((C387340F0n) MapsKt__MapsKt.getValue(this.LIZ, c387310F0k.LJIIJJI)).LIZ;
        int length = lazyLayoutAnimationArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            LazyLayoutAnimation lazyLayoutAnimation = lazyLayoutAnimationArr[i];
            int i3 = i2 + 1;
            if (lazyLayoutAnimation != null) {
                long jLIZIZ = c387310F0k.LIZIZ(i2);
                long j = lazyLayoutAnimation.LJFF;
                if (!C387380F0r.LIZIZ(j, LazyLayoutAnimation.LJIIL) && !C387380F0r.LIZIZ(j, jLIZIZ)) {
                    lazyLayoutAnimation.LIZIZ(C371070EZy.LIZ(((int) (jLIZIZ >> 32)) - ((int) (j >> 32)), C387380F0r.LIZJ(jLIZIZ) - C387380F0r.LIZJ(j)));
                }
                lazyLayoutAnimation.LJFF = jLIZIZ;
            }
            i++;
            i2 = i3;
        }
    }

    public static void LIZ(C387310F0k c387310F0k, int i, C387340F0n c387340F0n) {
        long jLIZ;
        int i2 = 0;
        long jLIZIZ = c387310F0k.LIZIZ(0);
        if (c387310F0k.LIZJ) {
            jLIZ = C387380F0r.LIZ(jLIZIZ, 0, i, 1);
        } else {
            jLIZ = C387380F0r.LIZ(jLIZIZ, i, 0, 2);
        }
        LazyLayoutAnimation[] lazyLayoutAnimationArr = c387340F0n.LIZ;
        int length = lazyLayoutAnimationArr.length;
        int i3 = 0;
        while (i2 < length) {
            LazyLayoutAnimation lazyLayoutAnimation = lazyLayoutAnimationArr[i2];
            int i4 = i3 + 1;
            if (lazyLayoutAnimation != null) {
                long jLIZIZ2 = c387310F0k.LIZIZ(i3);
                long jLIZ2 = C371070EZy.LIZ(((int) (jLIZIZ2 >> 32)) - ((int) (jLIZIZ >> 32)), C387380F0r.LIZJ(jLIZIZ2) - C387380F0r.LIZJ(jLIZIZ));
                lazyLayoutAnimation.LJFF = C371070EZy.LIZ(((int) (jLIZ >> 32)) + ((int) (jLIZ2 >> 32)), C387380F0r.LIZJ(jLIZ) + C387380F0r.LIZJ(jLIZ2));
            }
            i2++;
            i3 = i4;
        }
    }

    public final void LIZIZ(int i, int i2, int i3, List list, C387370F0q c387370F0q, boolean z, boolean z2, boolean z3, CoroutineScope coroutineScope) {
        int i4;
        int i5;
        boolean z4;
        long jLIZ;
        int i6;
        int i7;
        int iLIZIZ;
        int iLIZJ;
        C0F2N c0f2n = this.LIZIZ;
        C0F2N c0f2nLIZ = c387370F0q.LIZ.LIZ();
        this.LIZIZ = c0f2nLIZ;
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        int i8 = 0;
        loop0: while (true) {
            if (i8 < size) {
                C387310F0k c387310F0k = (C387310F0k) arrayList.get(i8);
                int iLIZJ2 = c387310F0k.LIZJ();
                for (int i9 = 0; i9 < iLIZJ2; i9++) {
                    Object objLJJJ = c387310F0k.LIZIZ.get(i9).LJJJ();
                    if ((objLJJJ instanceof C387820F2j) && objLJJJ != null) {
                        break loop0;
                    }
                }
                i8++;
            } else if (0 == 0 && this.LIZ.isEmpty()) {
                ((LinkedHashMap) this.LIZ).clear();
                this.LIZIZ = C0F2N.LIZ;
                this.LIZJ = -1;
                return;
            }
        }
        int i10 = this.LIZJ;
        C387310F0k c387310F0k2 = (C387310F0k) CollectionsKt___CollectionsKt.firstOrNull(list);
        if (c387310F0k2 != null) {
            i4 = c387310F0k2.LIZ;
        } else {
            i4 = 0;
        }
        this.LIZJ = i4;
        if (z) {
            i5 = i3;
            z4 = false;
            jLIZ = C371070EZy.LIZ(0, i);
        } else {
            i5 = i2;
            z4 = false;
            jLIZ = C371070EZy.LIZ(i, 0);
        }
        if (z2 || !z3) {
            z4 = true;
        }
        this.LIZLLL.addAll(((LinkedHashMap) this.LIZ).keySet());
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            C387310F0k c387310F0k3 = (C387310F0k) arrayList.get(i11);
            this.LIZLLL.remove(c387310F0k3.LJIIJJI);
            int iLIZJ3 = c387310F0k3.LIZJ();
            int i12 = 0;
            while (true) {
                if (i12 < iLIZJ3) {
                    Object objLJJJ2 = c387310F0k3.LIZIZ.get(i12).LJJJ();
                    if ((objLJJJ2 instanceof C387820F2j) && objLJJJ2 != null) {
                        C387340F0n c387340F0n = (C387340F0n) ((LinkedHashMap) this.LIZ).get(c387310F0k3.LJIIJJI);
                        if (c387340F0n == null) {
                            C387340F0n c387340F0n2 = new C387340F0n();
                            c387340F0n2.LIZ(c387310F0k3, coroutineScope);
                            this.LIZ.put(c387310F0k3.LJIIJJI, c387340F0n2);
                            if (c0f2n != null) {
                                iLIZIZ = c0f2n.LIZIZ(c387310F0k3.LJIIJJI);
                            } else {
                                iLIZIZ = -1;
                            }
                            if (c387310F0k3.LIZ != iLIZIZ && iLIZIZ != -1) {
                                if (iLIZIZ < i10) {
                                    ((ArrayList) this.LJ).add(c387310F0k3);
                                } else {
                                    ((ArrayList) this.LJFF).add(c387310F0k3);
                                }
                            } else {
                                long jLIZIZ = c387310F0k3.LIZIZ(0);
                                if (c387310F0k3.LIZJ) {
                                    iLIZJ = C387380F0r.LIZJ(jLIZIZ);
                                } else {
                                    iLIZJ = (int) (jLIZIZ >> 32);
                                }
                                LIZ(c387310F0k3, iLIZJ, c387340F0n2);
                                if (iLIZIZ == -1 && c0f2n != null) {
                                    for (LazyLayoutAnimation lazyLayoutAnimation : c387340F0n2.LIZ) {
                                        if (lazyLayoutAnimation != null) {
                                            lazyLayoutAnimation.LIZ();
                                        }
                                    }
                                }
                            }
                        } else if (z4) {
                            c387340F0n.LIZ(c387310F0k3, coroutineScope);
                            for (LazyLayoutAnimation lazyLayoutAnimation2 : c387340F0n.LIZ) {
                                if (lazyLayoutAnimation2 != null && !C387380F0r.LIZIZ(lazyLayoutAnimation2.LJFF, LazyLayoutAnimation.LJIIL)) {
                                    long j = lazyLayoutAnimation2.LJFF;
                                    lazyLayoutAnimation2.LJFF = C371070EZy.LIZ(((int) (j >> 32)) + ((int) (jLIZ >> 32)), C387380F0r.LIZJ(j) + C387380F0r.LIZJ(jLIZ));
                                }
                            }
                            LIZJ(c387310F0k3);
                        }
                    } else {
                        i12++;
                    }
                } else {
                    this.LIZ.remove(c387310F0k3.LJIIJJI);
                    break;
                }
            }
        }
        if (z4 && c0f2n != null) {
            ArrayList arrayList2 = (ArrayList) this.LJ;
            if (arrayList2.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS793S0100000_8(c0f2n, 6));
            }
            ArrayList arrayList3 = (ArrayList) this.LJ;
            int size3 = arrayList3.size();
            int i13 = 0;
            for (int i14 = 0; i14 < size3; i14++) {
                C387310F0k c387310F0k4 = (C387310F0k) arrayList3.get(i14);
                i13 += c387310F0k4.LJIILLIIL;
                LIZ(c387310F0k4, -i13, (C387340F0n) MapsKt__MapsKt.getValue(this.LIZ, c387310F0k4.LJIIJJI));
                LIZJ(c387310F0k4);
            }
            ArrayList arrayList4 = (ArrayList) this.LJFF;
            if (arrayList4.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList4, new AComparatorS793S0100000_8(c0f2n, 4));
            }
            ArrayList arrayList5 = (ArrayList) this.LJFF;
            int size4 = arrayList5.size();
            int i15 = 0;
            for (int i16 = 0; i16 < size4; i16++) {
                C387310F0k c387310F0k5 = (C387310F0k) arrayList5.get(i16);
                int i17 = i5 + i15;
                i15 += c387310F0k5.LJIILLIIL;
                LIZ(c387310F0k5, i17, (C387340F0n) MapsKt__MapsKt.getValue(this.LIZ, c387310F0k5.LJIIJJI));
                LIZJ(c387310F0k5);
            }
        }
        Iterator<Object> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int iLIZIZ2 = c0f2nLIZ.LIZIZ(next);
            if (iLIZIZ2 == -1) {
                this.LIZ.remove(next);
            } else {
                C387310F0k c387310F0kLIZIZ = c387370F0q.LIZIZ(iLIZIZ2);
                boolean z5 = true;
                c387310F0kLIZIZ.LJIJ = true;
                LazyLayoutAnimation[] lazyLayoutAnimationArr = ((C387340F0n) MapsKt__MapsKt.getValue(this.LIZ, next)).LIZ;
                int length = lazyLayoutAnimationArr.length;
                int i18 = 0;
                while (true) {
                    if (i18 < length) {
                        LazyLayoutAnimation lazyLayoutAnimation3 = lazyLayoutAnimationArr[i18];
                        if (lazyLayoutAnimation3 != null && lazyLayoutAnimation3.LIZLLL() == z5) {
                            break;
                        }
                        i18++;
                        z5 = true;
                    } else if (c0f2n != null && iLIZIZ2 == c0f2n.LIZIZ(next)) {
                        this.LIZ.remove(next);
                    }
                }
                if (iLIZIZ2 < this.LIZJ) {
                    ((ArrayList) this.LJI).add(c387310F0kLIZIZ);
                } else {
                    ((ArrayList) this.LJII).add(c387310F0kLIZIZ);
                }
            }
        }
        ArrayList arrayList6 = (ArrayList) this.LJI;
        if (arrayList6.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList6, new AComparatorS793S0100000_8(c0f2nLIZ, 7));
        }
        ArrayList arrayList7 = (ArrayList) this.LJI;
        int size5 = arrayList7.size();
        int i19 = 0;
        for (int i20 = 0; i20 < size5; i20++) {
            C387310F0k c387310F0k6 = (C387310F0k) arrayList7.get(i20);
            i19 += c387310F0k6.LJIILLIIL;
            if (z2) {
                i7 = ((C387310F0k) CollectionsKt___CollectionsKt.first(list)).LJIILJJIL - i19;
            } else {
                i7 = -i19;
            }
            c387310F0k6.LJ(i7, i2, i3);
            if (z4) {
                LIZJ(c387310F0k6);
            }
        }
        ArrayList arrayList8 = (ArrayList) this.LJII;
        if (arrayList8.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList8, new AComparatorS793S0100000_8(c0f2nLIZ, 5));
        }
        ArrayList arrayList9 = (ArrayList) this.LJII;
        int size6 = arrayList9.size();
        int i21 = 0;
        for (int i22 = 0; i22 < size6; i22++) {
            C387310F0k c387310F0k7 = (C387310F0k) arrayList9.get(i22);
            if (z2) {
                C387310F0k c387310F0k8 = (C387310F0k) CollectionsKt___CollectionsKt.last(list);
                i6 = c387310F0k8.LJIILJJIL + c387310F0k8.LJIILLIIL + i21;
            } else {
                i6 = i5 + i21;
            }
            i21 += c387310F0k7.LJIILLIIL;
            c387310F0k7.LJ(i6, i2, i3);
            if (z4) {
                LIZJ(c387310F0k7);
            }
        }
        List<C387310F0k> list2 = this.LJI;
        CollectionsKt___CollectionsJvmKt.reverse(list2);
        arrayList.addAll(0, list2);
        arrayList.addAll(this.LJII);
        ((ArrayList) this.LJ).clear();
        ((ArrayList) this.LJFF).clear();
        ((ArrayList) this.LJI).clear();
        ((ArrayList) this.LJII).clear();
        this.LIZLLL.clear();
    }
}
