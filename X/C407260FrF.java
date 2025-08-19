package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FrF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407260FrF {
    public static final long LIZIZ(int i, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Long l = (Long) ((LinkedHashMap) map).get(Integer.valueOf(i));
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static final long LIZ(int i, int i2, Map map) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Long l = (Long) linkedHashMap.get(Integer.valueOf(i));
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Long l2 = (Long) linkedHashMap.get(Integer.valueOf(i2));
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        return jLongValue - jLongValue2;
    }
}
