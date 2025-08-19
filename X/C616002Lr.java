package X;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C616002Lr {
    @JvmStatic
    public static void LIZ(Map result, Map dst, Map src) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(dst, "dst");
        Intrinsics.checkNotNullParameter(src, "src");
        for (Map.Entry entry : src.entrySet()) {
            Object obj = dst.get(entry.getKey());
            if (obj != null) {
                if (obj instanceof Map) {
                    Object value = entry.getValue();
                    if ((value instanceof Map) && value != null) {
                        Map map = (Map) obj;
                        Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
                        Set<String> set = C349570DgO.LIZJ;
                        Object value2 = entry.getValue();
                        Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                        LIZ(mutableMap, map, (Map) value2);
                        result.put(entry.getKey(), mutableMap);
                    } else {
                        result.put(entry.getKey(), entry.getValue());
                    }
                } else if (obj instanceof List) {
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) obj);
                    Object value3 = entry.getValue();
                    if ((value3 instanceof List) && value3 != null) {
                        Object value4 = entry.getValue();
                        Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        int i = 0;
                        for (Object obj2 : (List) value4) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            List list = (List) obj;
                            if (list.size() > i) {
                                if ((obj2 instanceof Map) && obj2 != null) {
                                    Object obj3 = list.get(i);
                                    if ((obj3 instanceof Map) && obj3 != null) {
                                        Map map2 = (Map) obj3;
                                        Map mutableMap2 = MapsKt__MapsKt.toMutableMap(map2);
                                        Set<String> set2 = C349570DgO.LIZJ;
                                        LIZ(mutableMap2, map2, (Map) obj2);
                                        mutableList.set(i, mutableMap2);
                                    } else {
                                        mutableList.set(i, obj2);
                                    }
                                } else {
                                    mutableList.set(i, obj2);
                                }
                            } else {
                                mutableList.add(obj2);
                            }
                            i = i2;
                        }
                        result.put(entry.getKey(), mutableList);
                    } else {
                        result.put(entry.getKey(), entry.getValue());
                    }
                } else {
                    result.put(entry.getKey(), entry.getValue());
                }
            } else {
                result.put(entry.getKey(), entry.getValue());
            }
        }
    }
}
