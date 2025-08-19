package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EWp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370200EWp {
    public static final Object LIZ(Object obj, Object other) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Object objLIZIZ = C382440EsJ.LIZIZ(obj);
        Object objLIZIZ2 = C382440EsJ.LIZIZ(other);
        boolean z = objLIZIZ instanceof Number;
        if ((z && (objLIZIZ2 instanceof C370390EXi)) || ((objLIZIZ instanceof C370390EXi) && (objLIZIZ2 instanceof Number))) {
            return Float.valueOf(Float.NaN);
        }
        boolean z2 = objLIZIZ instanceof Long;
        if (z2 && (objLIZIZ2 instanceof Long)) {
            return Long.valueOf(((Number) objLIZIZ).longValue() * ((Number) objLIZIZ2).longValue());
        }
        if ((objLIZIZ instanceof Double) && (objLIZIZ2 instanceof Double)) {
            return Double.valueOf(((Number) objLIZIZ).doubleValue() * ((Number) objLIZIZ2).doubleValue());
        }
        if (z2 && (objLIZIZ2 instanceof Long)) {
            Number number = (Number) objLIZIZ2;
            if (number.longValue() == 0) {
                return Float.valueOf(Float.POSITIVE_INFINITY);
            }
            return Long.valueOf(((Number) objLIZIZ).longValue() / number.longValue());
        }
        if (z && (objLIZIZ2 instanceof Number)) {
            return Double.valueOf(((Number) objLIZIZ).doubleValue() * ((Number) objLIZIZ2).doubleValue());
        }
        int i = 0;
        if ((objLIZIZ instanceof List) && (objLIZIZ2 instanceof Number)) {
            List list = (List) objLIZIZ;
            double dDoubleValue = ((Number) objLIZIZ2).doubleValue();
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            while (i < size) {
                arrayList.add(Double.valueOf(((Number) list.get(i)).doubleValue() * dDoubleValue));
                i++;
            }
            return arrayList;
        }
        if (z && (objLIZIZ2 instanceof List)) {
            List list2 = (List) objLIZIZ2;
            double dDoubleValue2 = ((Number) objLIZIZ).doubleValue();
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            while (i < size2) {
                arrayList2.add(Double.valueOf(((Number) list2.get(i)).doubleValue() * dDoubleValue2));
                i++;
            }
            return arrayList2;
        }
        if (!(objLIZIZ instanceof CharSequence) && !(objLIZIZ2 instanceof CharSequence)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cant multiply ");
            sb.append(objLIZIZ);
            sb.append(" by ");
            sb.append(objLIZIZ2);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return Double.valueOf(Double.parseDouble(objLIZIZ.toString()) * Double.parseDouble(objLIZIZ2.toString()));
    }
}
