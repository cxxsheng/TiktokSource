package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386711IOk {
    public static List LIZ(C2386701IOj c2386701IOj, int i, C2386701IOj c2386701IOj2, boolean z, boolean z2, boolean z3) {
        boolean z4;
        List listEmptyList;
        int iLJFF;
        boolean zLJJIIJ;
        boolean z5;
        int i2;
        C1GOJ c1gojLJJIJLIJ;
        HashMap<C1GOJ, C1GVF> map;
        int i3;
        int iLJIILIIL = c2386701IOj.LJIILIIL(i);
        int i4 = i + iLJIILIIL;
        int iLJ = c2386701IOj.LJ(c2386701IOj.LJIIL(i), c2386701IOj.LIZIZ);
        int iLJ2 = c2386701IOj.LJ(c2386701IOj.LJIIL(i4), c2386701IOj.LIZIZ);
        int i5 = iLJ2 - iLJ;
        if (i >= 0 && (c2386701IOj.LIZIZ[(c2386701IOj.LJIIL(i) * 5) + 1] & 201326592) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        c2386701IOj2.LJIILL(iLJIILIIL);
        c2386701IOj2.LJIILLIIL(i5, c2386701IOj2.LJIIZILJ);
        if (c2386701IOj.LJFF < i4) {
            c2386701IOj.LJIJJ(i4);
        }
        if (c2386701IOj.LJIIIZ < iLJ2) {
            c2386701IOj.LJIJJLI(iLJ2, i4);
        }
        int[] iArr = c2386701IOj2.LIZIZ;
        int i6 = c2386701IOj2.LJIIZILJ;
        int i7 = i6 * 5;
        ArraysKt.copyInto(c2386701IOj.LIZIZ, iArr, i7, i * 5, i4 * 5);
        Object[] objArr = c2386701IOj2.LIZJ;
        int i8 = c2386701IOj2.LJII;
        ArraysKt.copyInto(c2386701IOj.LIZJ, objArr, i8, iLJ, iLJ2);
        int i9 = c2386701IOj2.LJIJI;
        iArr[i7 + 2] = i9;
        int i10 = i6 - i;
        int i11 = i6 + iLJIILIIL;
        int iLJ3 = i8 - c2386701IOj2.LJ(i6, iArr);
        int i12 = c2386701IOj2.LJIIJJI;
        int i13 = c2386701IOj2.LJIIJ;
        int length = objArr.length;
        for (int i14 = i6; i14 < i11; i14++) {
            if (i14 != i6) {
                int i15 = (i14 * 5) + 2;
                iArr[i15] = iArr[i15] + i10;
            }
            int iLJ4 = c2386701IOj2.LJ(i14, iArr) + iLJ3;
            if (i12 < i14) {
                i3 = 0;
            } else {
                i3 = c2386701IOj2.LJIIIZ;
            }
            if (iLJ4 > i3) {
                iLJ4 = -(((length - i13) - iLJ4) + 1);
            }
            iArr[(i14 * 5) + 4] = iLJ4;
            if (i14 == i12) {
                i12++;
            }
        }
        c2386701IOj2.LJIIJJI = i12;
        int iLJ5 = C2386821IOv.LJ(c2386701IOj.LIZLLL, i, c2386701IOj.LJIIJ());
        int iLJ6 = C2386821IOv.LJ(c2386701IOj.LIZLLL, i4, c2386701IOj.LJIIJ());
        if (iLJ5 < iLJ6) {
            ArrayList<C1GOJ> arrayList = c2386701IOj.LIZLLL;
            ArrayList arrayList2 = new ArrayList(iLJ6 - iLJ5);
            for (int i16 = iLJ5; i16 < iLJ6; i16++) {
                C1GOJ c1goj = arrayList.get(i16);
                c1goj.LIZ += i10;
                arrayList2.add(c1goj);
            }
            c2386701IOj2.LIZLLL.addAll(C2386821IOv.LJ(c2386701IOj2.LIZLLL, c2386701IOj2.LJIIZILJ, c2386701IOj2.LJIIJ()), arrayList2);
            arrayList.subList(iLJ5, iLJ6).clear();
            listEmptyList = arrayList2;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((!listEmptyList.isEmpty()) && (map = c2386701IOj.LJ) != null) {
            HashMap<C1GOJ, C1GVF> map2 = c2386701IOj2.LJ;
            int size = listEmptyList.size();
            int i17 = 0;
            HashMap map3 = map2;
            while (i17 < size) {
                Object obj = listEmptyList.get(i17);
                C1GVF c1gvf = map.get(obj);
                if (c1gvf != null) {
                    map.remove(obj);
                    map3 = map3;
                    if (map3 == null) {
                        HashMap<C1GOJ, C1GVF> map4 = new HashMap<>();
                        c2386701IOj2.LJ = map4;
                        map3 = map4;
                    }
                    map3.put(obj, c1gvf);
                }
                i17++;
                map3 = map3;
            }
            if (map.isEmpty()) {
                c2386701IOj.LJ = null;
            }
        }
        int i18 = c2386701IOj2.LJIJI;
        C1GVF c1gvfLJJIJIIJIL = c2386701IOj2.LJJIJIIJIL(i9);
        if (c1gvfLJJIJIIJIL != null) {
            int iLIZJ = i18 + 1;
            int i19 = c2386701IOj2.LJIIZILJ;
            int i20 = -1;
            while (iLIZJ < i19) {
                i20 = iLIZJ;
                iLIZJ = C2386821IOv.LIZJ(iLIZJ, c2386701IOj2.LIZIZ) + iLIZJ;
            }
            ArrayList<Object> arrayList3 = c1gvfLJJIJIIJIL.LIZIZ;
            if (arrayList3 == null) {
                arrayList3 = new ArrayList<>();
                c1gvfLJJIJIIJIL.LIZIZ = arrayList3;
            }
            if (i20 >= 0 && (c1gojLJJIJLIJ = c2386701IOj2.LJJIJLIJ(i20)) != null) {
                int size2 = arrayList3.size();
                i2 = 0;
                while (true) {
                    if (i2 < size2) {
                        Object obj2 = arrayList3.get(i2);
                        if (Intrinsics.areEqual(obj2, c1gojLJJIJLIJ) || ((obj2 instanceof C1GVF) && ((C1GVF) obj2).LIZ(c1gojLJJIJLIJ))) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
            } else {
                i2 = 0;
            }
            arrayList3.add(i2, c2386701IOj2.LIZIZ(i19));
        }
        int iLJJI = c2386701IOj.LJJI(i);
        if (z3) {
            if (z) {
                if (iLJJI >= 0) {
                    z5 = true;
                    c2386701IOj.LJJIJIL();
                    c2386701IOj.LIZ(iLJJI - c2386701IOj.LJIIZILJ);
                    c2386701IOj.LJJIJIL();
                } else {
                    z5 = false;
                }
                c2386701IOj.LIZ(i - c2386701IOj.LJIIZILJ);
                zLJJIIJ = c2386701IOj.LJJIII();
                if (z5) {
                    c2386701IOj.LJJIJ();
                    c2386701IOj.LJI();
                    c2386701IOj.LJJIJ();
                    c2386701IOj.LJI();
                }
            } else {
                zLJJIIJ = c2386701IOj.LJJIIJ(i, iLJIILIIL);
                c2386701IOj.LJJIIJZLJL(iLJ, i5, i - 1);
            }
            if (!(!zLJJIIJ)) {
                "Unexpectedly removed anchors".toString();
                C2386691IOi.LIZIZ("Unexpectedly removed anchors");
                throw null;
            }
        }
        int i21 = c2386701IOj2.LJIILIIL;
        if (C2386821IOv.LIZLLL(i6, iArr)) {
            iLJFF = 1;
        } else {
            iLJFF = C2386821IOv.LJFF(i6, iArr);
        }
        c2386701IOj2.LJIILIIL = i21 + iLJFF;
        if (z2) {
            c2386701IOj2.LJIIZILJ = i11;
            c2386701IOj2.LJII = i8 + i5;
        }
        if (z4) {
            c2386701IOj2.LJJJ(i9);
        }
        return listEmptyList;
    }
}
