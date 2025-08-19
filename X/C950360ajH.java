package X;

import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ajH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950360ajH {
    public static final <K, V> ArrayList<K> LIZLLL(Map<K, V> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return new ArrayList<>(map.keySet());
    }

    public static final void LIZ(Object obj, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.remove(obj);
    }

    public static final boolean LIZJ(Object obj, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return map.containsKey(obj);
    }

    public static final <K, V> void LIZIZ(Map<K, V> map, Function2<? super V, ? super K, Unit> callback) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        for (Map.Entry<K, V> entry : map.entrySet()) {
            callback.invoke(entry.getValue(), entry.getKey());
        }
    }

    public static final void LJ(Map map, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put(obj, obj2);
    }
}
