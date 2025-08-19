package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.IntRange;

/* renamed from: X.02Dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C594102Dg {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.021O
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            IntRange intRange = new IntRange(1, 10);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
            Iterator<Integer> it = intRange.iterator();
            int i = 0;
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(TuplesKt.to(Integer.valueOf(i), Double.valueOf(Math.pow(10.0d, iNextInt))));
                i = i2;
            }
            return MapsKt__MapsKt.toMap(arrayList);
        }
    });

    public static final double LIZ(double d, int i) {
        if (i <= 0) {
            return MathKt__MathJVMKt.roundToLong(d);
        }
        Double d2 = (Double) ((Map) LIZ.getValue()).get(Integer.valueOf(i - 1));
        if (d2 != null) {
            return MathKt__MathJVMKt.roundToInt(d * r1) / d2.doubleValue();
        }
        return d;
    }
}
