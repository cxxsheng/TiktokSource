package X;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.18mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21428218mj {
    public static final String LIZJ(Object obj) {
        if (obj instanceof C21428318mk) {
            Object obj2 = ((C21428318mk) obj).LIZLLL;
            if (obj2 == null) {
                return null;
            }
            return obj2.toString();
        }
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public static final Boolean LIZLLL(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 3569038) {
            if (iHashCode == 97196323 && str.equals("false")) {
                return Boolean.FALSE;
            }
            return null;
        }
        if (str.equals("true")) {
            return Boolean.TRUE;
        }
        return null;
    }

    public static final Map<String, Object> LJ(Map<String, ? extends Object> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            if (value != null) {
                linkedHashMap2.put(key, value);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
            }
        }
        return linkedHashMap2;
    }

    public static final Map<String, Object> LIZIZ(Map<String, ? extends Object> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                Object string = null;
                if (value instanceof Map) {
                    String key = entry.getKey();
                    Object value2 = entry.getValue();
                    if (!(value2 instanceof Map)) {
                        value2 = null;
                    }
                    Object objLIZIZ = LIZIZ((Map) value2);
                    if (objLIZIZ instanceof Object) {
                        string = objLIZIZ;
                    }
                    map2.put(key, string);
                } else if (value instanceof C21428318mk) {
                    String key2 = entry.getKey();
                    Object value3 = entry.getValue();
                    if (!(value3 instanceof C21428318mk)) {
                        value3 = null;
                    }
                    C21428318mk c21428318mk = (C21428318mk) value3;
                    if (c21428318mk != null) {
                        string = c21428318mk.LIZLLL;
                    }
                    map2.put(key2, string);
                } else if (!(value instanceof Boolean) && !(value instanceof Integer) && !(value instanceof Long) && !(value instanceof Float) && !(value instanceof Double) && !(value instanceof String)) {
                    String key3 = entry.getKey();
                    Object value4 = entry.getValue();
                    if (value4 != null) {
                        string = value4.toString();
                    }
                    map2.put(key3, string);
                } else {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return map2;
    }

    public static final Object LIZ(String castToClassType, C21428318mk atmDataRule) {
        Intrinsics.checkNotNullParameter(castToClassType, "$this$castToClassType");
        Intrinsics.checkNotNullParameter(atmDataRule, "atmDataRule");
        AbstractC21428718mo abstractC21428718mo = atmDataRule.LIZIZ;
        if (!Intrinsics.areEqual(abstractC21428718mo, C21429518mw.LIZIZ)) {
            if (Intrinsics.areEqual(abstractC21428718mo, C21429018mr.LIZIZ)) {
                return LIZLLL(castToClassType);
            }
            if (Intrinsics.areEqual(abstractC21428718mo, C21429318mu.LIZIZ)) {
                return StringsKt__StringNumberConversionsKt.toIntOrNull(castToClassType);
            }
            if (Intrinsics.areEqual(abstractC21428718mo, C21429418mv.LIZIZ)) {
                return StringsKt__StringNumberConversionsKt.toLongOrNull(castToClassType);
            }
            if (Intrinsics.areEqual(abstractC21428718mo, C21429218mt.LIZIZ)) {
                return StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(castToClassType);
            }
            if (Intrinsics.areEqual(abstractC21428718mo, C21429118ms.LIZIZ)) {
                return StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(castToClassType);
            }
            return null;
        }
        return castToClassType;
    }
}
