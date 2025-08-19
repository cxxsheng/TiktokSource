package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.02Np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C621002Np {
    public static final Map<String, Object> LJI(Map<?, ?> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                linkedHashMap.put(String.valueOf(entry.getKey()), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static final List<Integer> LJFF(List<?> list) {
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            if (obj instanceof Integer) {
                iIntValue = ((Number) obj).intValue();
            } else if (obj instanceof Float) {
                iIntValue = (int) ((Number) obj).floatValue();
            } else if (obj instanceof Double) {
                iIntValue = (int) ((Number) obj).doubleValue();
            } else if (obj instanceof Long) {
                iIntValue = (int) ((Number) obj).longValue();
            } else if ((obj instanceof String) && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) obj)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            arrayList.add(Integer.valueOf(iIntValue));
        }
        return arrayList;
    }

    public static final Boolean LIZ(String key, Boolean bool, Map map) {
        Boolean bool2;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if ((obj instanceof Boolean) && (bool2 = (Boolean) obj) != null) {
            return bool2;
        }
        return bool;
    }

    public static final int LIZIZ(Map<?, ?> map, String key, int i) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return (int) LIZJ(i, key, map);
    }

    public static final String LJ(Map<?, ?> map, String key, String str) {
        String string;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj != null && (string = obj.toString()) != null) {
            return string;
        }
        return str;
    }

    public static final long LIZJ(long j, String key, Map map) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj instanceof Long) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof Float) {
            return (long) ((Number) obj).floatValue();
        }
        if (obj instanceof Double) {
            return (long) ((Number) obj).doubleValue();
        }
        if (!(obj instanceof String) || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) obj)) == null) {
            return j;
        }
        return longOrNull.longValue();
    }
}
