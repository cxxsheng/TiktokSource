package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.util.ArrayList;
import java.util.List;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0EsJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382440EsJ {
    public static final Object LIZIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof Byte) {
            return Long.valueOf(((Number) obj).byteValue());
        }
        if (obj instanceof UByte) {
            return Long.valueOf(((UByte) obj).m1934unboximpl() & 255);
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Number) obj).shortValue());
        }
        if (obj instanceof UShort) {
            return Long.valueOf(((UShort) obj).m2197unboximpl() & EnvExperiment.INTERVAL_MASK);
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof UInt) {
            return Long.valueOf(((UInt) obj).m2013unboximpl() & 4294967295L);
        }
        if (obj instanceof ULong) {
            return Long.valueOf(((ULong) obj).m2092unboximpl());
        }
        if (!(obj instanceof Float)) {
            return obj;
        }
        return Double.valueOf(((Number) obj).floatValue());
    }

    public static final Object LIZ(Object obj, Object other) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Object objLIZIZ = LIZIZ(obj);
        Object objLIZIZ2 = LIZIZ(other);
        boolean z = objLIZIZ instanceof Number;
        if ((z && (objLIZIZ2 instanceof C370390EXi)) || ((objLIZIZ instanceof C370390EXi) && (objLIZIZ2 instanceof Number))) {
            return Float.valueOf(Float.NaN);
        }
        if ((objLIZIZ instanceof Long) && (objLIZIZ2 instanceof Long)) {
            return Long.valueOf(((Number) objLIZIZ).longValue() + ((Number) objLIZIZ2).longValue());
        }
        if (z && (objLIZIZ2 instanceof Number)) {
            return Double.valueOf(((Number) objLIZIZ).doubleValue() + ((Number) objLIZIZ2).doubleValue());
        }
        boolean z2 = objLIZIZ instanceof List;
        if (z2 && (objLIZIZ2 instanceof List)) {
            List list = (List) objLIZIZ;
            List list2 = (List) objLIZIZ2;
            int iMin = Math.min(list.size(), list2.size());
            ArrayList arrayList = new ArrayList(iMin);
            for (int i = 0; i < iMin; i++) {
                arrayList.add(Double.valueOf(((Number) list.get(i)).doubleValue() + ((Number) list2.get(i)).doubleValue()));
            }
            return arrayList;
        }
        if (z2 && (objLIZIZ2 instanceof Number)) {
            if (TypeIntrinsics.isMutableList(objLIZIZ)) {
                TypeIntrinsics.asMutableList(objLIZIZ);
                List list3 = (List) objLIZIZ;
                list3.set(0, Double.valueOf(((Number) list3.get(0)).doubleValue() + ((Number) objLIZIZ2).doubleValue()));
                return objLIZIZ;
            }
            return LIZ(Double.valueOf(((Number) CollectionsKt___CollectionsKt.first((List) objLIZIZ)).doubleValue() + ((Number) objLIZIZ2).doubleValue()), CollectionsKt___CollectionsKt.drop((Iterable) objLIZIZ, 1));
        }
        if (z && (objLIZIZ2 instanceof List)) {
            if (TypeIntrinsics.isMutableList(objLIZIZ2)) {
                TypeIntrinsics.asMutableList(objLIZIZ2);
                List list4 = (List) objLIZIZ2;
                list4.set(0, Double.valueOf(((Number) list4.get(0)).doubleValue() + ((Number) objLIZIZ).doubleValue()));
                return objLIZIZ2;
            }
            return LIZ(Double.valueOf(((Number) objLIZIZ).doubleValue() + ((Number) CollectionsKt___CollectionsKt.first((List) objLIZIZ2)).doubleValue()), CollectionsKt___CollectionsKt.drop((Iterable) objLIZIZ2, 1));
        }
        if (objLIZIZ instanceof CharSequence) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(objLIZIZ);
            sb.append(objLIZIZ2);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Cant calculate the sum of ");
        sb2.append(objLIZIZ);
        sb2.append(" and ");
        sb2.append(objLIZIZ2);
        String strRelease = StringBuilderCache.release(sb2);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
