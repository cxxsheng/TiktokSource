package X;

import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pSP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516500pSP {
    @JvmStatic
    public static final JavaOnlyMap LIZ(JavaOnlyMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() instanceof JavaOnlyMap) {
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyMap");
                JavaOnlyMap javaOnlyMap = (JavaOnlyMap) value;
                if (javaOnlyMap.containsKey("__lynx_val__")) {
                    map.put(entry.getKey(), javaOnlyMap.get("__lynx_val__"));
                } else {
                    String key = entry.getKey();
                    LIZ(javaOnlyMap);
                    map.put(key, javaOnlyMap);
                }
            } else {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return map;
    }

    @Deprecated(message = "不要用原生lynx了，用ReadableMapWrapper")
    @JvmStatic
    public static final Map<String, Object> LIZIZ(JavaOnlyMap map, String... excludeKeys) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(excludeKeys, "excludeKeys");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            ReadableType type = map.getType(strNextKey);
            if (!ArraysKt___ArraysKt.contains(excludeKeys, strNextKey) && type != null) {
                switch (C1516510pSQ.LIZ[type.ordinal()]) {
                    case 1:
                        Intrinsics.checkNotNull(strNextKey);
                        linkedHashMap.put(strNextKey, Boolean.valueOf(map.getBoolean(strNextKey)));
                        break;
                    case 2:
                        Intrinsics.checkNotNull(strNextKey);
                        linkedHashMap.put(strNextKey, Double.valueOf(map.getDouble(strNextKey)));
                        break;
                    case 3:
                        Intrinsics.checkNotNull(strNextKey);
                        linkedHashMap.put(strNextKey, Integer.valueOf(map.getInt(strNextKey)));
                        break;
                    case 4:
                        Intrinsics.checkNotNull(strNextKey);
                        linkedHashMap.put(strNextKey, Long.valueOf(map.getLong(strNextKey)));
                        break;
                    case 5:
                        Intrinsics.checkNotNull(strNextKey);
                        String string = map.getString(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        linkedHashMap.put(strNextKey, string);
                        break;
                    case 6:
                        JavaOnlyMap javaOnlyMapDeepClone = JavaOnlyMap.deepClone(map.getMap(strNextKey));
                        Intrinsics.checkNotNull(strNextKey);
                        Intrinsics.checkNotNull(javaOnlyMapDeepClone);
                        linkedHashMap.put(strNextKey, LIZIZ(javaOnlyMapDeepClone, new String[0]));
                        break;
                }
            }
        }
        return linkedHashMap;
    }
}
