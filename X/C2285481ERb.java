package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

/* renamed from: X.1ERb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285481ERb {
    public final int LIZ;
    public final int LIZIZ;
    public final List<C1ERH> LIZJ;
    public final List<C1ERI> LIZLLL;
    public final float[] LJ;

    public C2285481ERb() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    public C2285481ERb(int i, int i2, List list, List list2, float[] fArr) {
        boolean z;
        boolean z2;
        boolean z3;
        ?? arrayList;
        boolean z4;
        Integer numValueOf = Integer.valueOf(i);
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        C1ERJ.LIZ(numValueOf, "frame_rate", z);
        this.LIZ = numValueOf.intValue();
        Integer numValueOf2 = Integer.valueOf(i2);
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1ERJ.LIZ(numValueOf2, "animation_frame_count", z2);
        this.LIZIZ = numValueOf2.intValue();
        List<C1ERH> listLIZ = C1ERX.LIZ(list);
        if (list.size() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C1ERJ.LIZ(listLIZ, "features", z3);
        this.LIZJ = listLIZ;
        if (list2 != null && !list2.isEmpty()) {
            arrayList = new ArrayList();
            Stack stack = new Stack();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                C1ERI c1eri = (C1ERI) it.next();
                if (c1eri.LIZIZ == 0) {
                    stack.push(c1eri);
                    it.remove();
                }
            }
            while (!stack.isEmpty()) {
                C1ERI c1eri2 = (C1ERI) stack.pop();
                arrayList.add(c1eri2);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    C1ERI c1eri3 = (C1ERI) it2.next();
                    if (c1eri3.LIZIZ == c1eri2.LIZ) {
                        stack.push(c1eri3);
                    }
                }
            }
        } else {
            arrayList = Collections.EMPTY_LIST;
        }
        List<C1ERI> listLIZ2 = C1ERX.LIZ(arrayList);
        if (arrayList != 0 && arrayList.size() != 0) {
            HashSet hashSet = new HashSet(arrayList.size());
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                Integer numValueOf3 = Integer.valueOf(((C1ERI) arrayList.get(i3)).LIZ);
                if (hashSet.contains(numValueOf3)) {
                    z4 = false;
                    break;
                }
                hashSet.add(numValueOf3);
            }
            z4 = true;
        } else {
            z4 = true;
        }
        C1ERJ.LIZ(listLIZ2, "animation_groups", z4);
        this.LIZLLL = listLIZ2;
        C1ERJ.LIZ(fArr, "canvas_size", fArr.length == 2 && fArr[0] > 0.0f && fArr[1] > 0.0f);
        this.LJ = fArr;
    }
}
