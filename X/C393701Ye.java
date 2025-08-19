package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C393701Ye {
    public final List<List<Pair<Long, Float>>> LIZ;

    public C393701Ye() {
        ArrayList arrayList = new ArrayList(7);
        int i = 0;
        do {
            arrayList.add(new ArrayList());
            i++;
        } while (i < 7);
        this.LIZ = arrayList;
    }

    public final synchronized List<Float> LIZ() {
        ArrayList arrayList;
        List<List<Pair<Long, Float>>> list = this.LIZ;
        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (List<Pair<Long, Float>> list2 : list) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(Float.valueOf(((Number) ((Pair) it.next()).getSecond()).floatValue()));
            }
            arrayList.add(Float.valueOf((float) CollectionsKt___CollectionsKt.averageOfFloat(arrayList2)));
        }
        return arrayList;
    }

    public final synchronized void LIZIZ(boolean z, Float... variableValues) {
        Intrinsics.checkNotNullParameter(variableValues, "variableValues");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        if (z) {
            int length = variableValues.length;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                if (variableValues[i] == null) {
                    ((List) ((ArrayList) this.LIZ).get(i2)).clear();
                }
                i++;
                i2 = i3;
            }
        } else {
            int length2 = variableValues.length;
            int i4 = 0;
            int i5 = 0;
            while (i4 < length2) {
                Float f = variableValues[i4];
                int i6 = i5 + 1;
                if (f != null) {
                    ((List) ((ArrayList) this.LIZ).get(i5)).add(TuplesKt.to(Long.valueOf(jCurrentTimeMillis), Float.valueOf(f.floatValue())));
                }
                Iterable iterable = (Iterable) ((ArrayList) this.LIZ).get(i5);
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    int i7 = 0;
                    while (it.hasNext()) {
                        if (((Number) ((Pair) it.next()).getFirst()).longValue() <= jCurrentTimeMillis - 60000 && (i7 = i7 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                    for (int i8 = 0; i8 < i7; i8++) {
                        ((List) ((ArrayList) this.LIZ).get(i5)).remove(0);
                    }
                }
                i4++;
                i5 = i6;
            }
        }
    }
}
