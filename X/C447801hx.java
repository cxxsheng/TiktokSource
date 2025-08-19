package X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C447801hx {
    public static final boolean LIZIZ(Map<String, Set<String>> map, Map<String, Set<String>> map2) {
        boolean z = false;
        for (Map.Entry<String, Set<String>> entry : map2.entrySet()) {
            String key = entry.getKey();
            Set<String> value = entry.getValue();
            boolean z2 = true;
            if (map.containsKey(key)) {
                Set<String> set = map.get(key);
                if ((set == null || !set.addAll(value)) && !z) {
                    z2 = false;
                }
            } else {
                map.put(key, value);
            }
            z = z2;
        }
        return z;
    }

    public static final Map<String, Set<String>> LIZ(Map<String, Set<String>> map, Map<String, Set<String>> map2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Set<String>> entry : map2.entrySet()) {
            String key = entry.getKey();
            Set<String> value = entry.getValue();
            if (map.containsKey(key)) {
                Set<String> set = map2.get(key);
                if (set == null) {
                    Intrinsics.throwNpe();
                }
                Set<String> set2 = set;
                Set<String> set3 = map.get(key);
                if (set3 == null) {
                    Intrinsics.throwNpe();
                }
                Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(CollectionsKt___CollectionsKt.subtract(set2, set3));
                if (!mutableSet.isEmpty()) {
                    linkedHashMap.put(key, mutableSet);
                }
            } else {
                linkedHashMap.put(key, value);
                map.put(key, value);
            }
        }
        return linkedHashMap;
    }
}
