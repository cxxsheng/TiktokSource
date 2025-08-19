package X;

import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0ODZ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ODZ {
    public static final String LIZ(long j) {
        String strValueOf = String.valueOf(j);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        Iterator<Integer> it = RangesKt___RangesKt.downTo(strValueOf.length() - 1, 0).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (i != 0 && i % 3 == 0) {
                sb.append(',');
            }
            sb.append(strValueOf.charAt(iNextInt));
            i++;
        }
        sb.reverse();
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.reverse().toString()");
        return string;
    }
}
