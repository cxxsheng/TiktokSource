package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EX0, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EX0 {
    public static final Object LIZ(Object a, Object b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Object objLIZIZ = C382440EsJ.LIZIZ(a);
        Object objLIZIZ2 = C382440EsJ.LIZIZ(b);
        if ((objLIZIZ instanceof Long) && (objLIZIZ2 instanceof Long)) {
            return Long.valueOf(((Number) objLIZIZ).longValue() % ((Number) objLIZIZ2).longValue());
        }
        if ((objLIZIZ instanceof Number) && (objLIZIZ2 instanceof Number)) {
            return Double.valueOf(((Number) objLIZIZ).doubleValue() % ((Number) objLIZIZ2).doubleValue());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can't get mod of ");
        sb.append(objLIZIZ);
        sb.append(" and ");
        sb.append(objLIZIZ2);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
