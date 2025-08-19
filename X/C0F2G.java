package X;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.ranges.IntRange;

/* renamed from: X.0F2G, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F2G {
    public static final List<Integer> LIZ(C0F2J c0f2j, C0FAS c0fas, C0F2I c0f2i) {
        IntRange empty;
        if (!c0f2i.LIZ.LJIIJ() && c0fas.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (c0f2i.LIZ.LJIIJ()) {
            C392820FLp<C0F2H> c392820FLp = c0f2i.LIZ;
            if (!c392820FLp.LJIIIZ()) {
                int i = c392820FLp.a[0].LIZ;
                C392820FLp<C0F2H> c392820FLp2 = c0f2i.LIZ;
                int i2 = c392820FLp2.c;
                if (i2 > 0) {
                    C0F2H[] c0f2hArr = c392820FLp2.a;
                    int i3 = 0;
                    do {
                        int i4 = c0f2hArr[i3].LIZ;
                        if (i4 < i) {
                            i = i4;
                        }
                        i3++;
                    } while (i3 < i2);
                }
                if (i >= 0) {
                    C392820FLp<C0F2H> c392820FLp3 = c0f2i.LIZ;
                    if (!c392820FLp3.LJIIIZ()) {
                        int i5 = c392820FLp3.a[0].LIZIZ;
                        C392820FLp<C0F2H> c392820FLp4 = c0f2i.LIZ;
                        int i6 = c392820FLp4.c;
                        if (i6 > 0) {
                            C0F2H[] c0f2hArr2 = c392820FLp4.a;
                            int i7 = 0;
                            do {
                                int i8 = c0f2hArr2[i7].LIZIZ;
                                if (i8 > i5) {
                                    i5 = i8;
                                }
                                i7++;
                            } while (i7 < i6);
                        }
                        empty = new IntRange(i, Math.min(i5, c0f2j.getItemCount() - 1));
                    } else {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                } else {
                    "negative minIndex".toString();
                    throw new IllegalArgumentException("negative minIndex");
                }
            } else {
                throw new NoSuchElementException("MutableVector is empty.");
            }
        } else {
            empty = IntRange.Companion.getEMPTY();
        }
        int size = c0fas.size();
        for (int i9 = 0; i9 < size; i9++) {
            C0F2S c0f2s = (C0F2S) c0fas.get(i9);
            int iLIZ = C0F2F.LIZ(c0f2j, c0f2s.getIndex(), c0f2s.getKey());
            int first = empty.getFirst();
            if ((iLIZ > empty.getLast() || first > iLIZ) && iLIZ >= 0 && iLIZ < c0f2j.getItemCount()) {
                arrayList.add(Integer.valueOf(iLIZ));
            }
        }
        int first2 = empty.getFirst();
        int last = empty.getLast();
        if (first2 <= last) {
            while (true) {
                arrayList.add(Integer.valueOf(first2));
                if (first2 == last) {
                    break;
                }
                first2++;
            }
        }
        return arrayList;
    }
}
