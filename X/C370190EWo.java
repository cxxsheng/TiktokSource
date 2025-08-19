package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370190EWo {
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
            return Long.valueOf(((Number) objLIZIZ).longValue() - ((Number) objLIZIZ2).longValue());
        }
        if ((objLIZIZ instanceof Double) && (objLIZIZ2 instanceof Double)) {
            return Double.valueOf(((Number) objLIZIZ).doubleValue() - ((Number) objLIZIZ2).doubleValue());
        }
        if (z && (objLIZIZ2 instanceof Number)) {
            return Double.valueOf(((Number) objLIZIZ).doubleValue() - ((Number) objLIZIZ2).doubleValue());
        }
        if ((objLIZIZ instanceof List) && (objLIZIZ2 instanceof List)) {
            List list = (List) objLIZIZ;
            List list2 = (List) objLIZIZ2;
            int iMin = Math.min(list.size(), list2.size());
            ArrayList arrayList = new ArrayList(iMin);
            for (int i = 0; i < iMin; i++) {
                arrayList.add(Double.valueOf(((Number) list.get(i)).doubleValue() - ((Number) list2.get(i)).doubleValue()));
            }
            return arrayList;
        }
        if (!(objLIZIZ instanceof CharSequence) && !(objLIZIZ2 instanceof CharSequence)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cant subtract ");
            sb.append(objLIZIZ2);
            sb.append(" from ");
            sb.append(objLIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return Double.valueOf(Double.parseDouble(objLIZIZ.toString()) - Double.parseDouble(objLIZIZ2.toString()));
    }
}
