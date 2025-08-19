package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370290EWy {
    public static final Object LIZ(Object obj, Object other) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Object objLIZIZ = C382440EsJ.LIZIZ(obj);
        Object objLIZIZ2 = C382440EsJ.LIZIZ(other);
        boolean z = objLIZIZ instanceof Number;
        if ((z && (objLIZIZ2 instanceof C370390EXi)) || ((objLIZIZ instanceof C370390EXi) && (objLIZIZ2 instanceof Number))) {
            return Float.valueOf(Float.NaN);
        }
        if ((objLIZIZ instanceof Long) && (objLIZIZ2 instanceof Long)) {
            Number number = (Number) objLIZIZ2;
            if (number.longValue() == 0) {
                return Double.valueOf(Double.POSITIVE_INFINITY);
            }
            Number number2 = (Number) objLIZIZ;
            if (number2.longValue() % number.longValue() == 0) {
                return Long.valueOf(number2.longValue() / number.longValue());
            }
            return Double.valueOf(number2.longValue() / number.doubleValue());
        }
        if (z && (objLIZIZ2 instanceof Number)) {
            return Double.valueOf(((Number) objLIZIZ).doubleValue() / ((Number) objLIZIZ2).doubleValue());
        }
        if ((objLIZIZ instanceof List) && (objLIZIZ2 instanceof Number)) {
            List list = (List) objLIZIZ;
            double dDoubleValue = ((Number) objLIZIZ2).doubleValue();
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(Double.valueOf(((Number) list.get(i)).doubleValue() / dDoubleValue));
            }
            return arrayList;
        }
        if (!(objLIZIZ instanceof CharSequence) && !(objLIZIZ2 instanceof CharSequence)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cant divide ");
            sb.append(objLIZIZ);
            sb.append(" by ");
            sb.append(objLIZIZ2);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return Double.valueOf(Double.parseDouble(objLIZIZ.toString()) / Double.parseDouble(objLIZIZ2.toString()));
    }
}
