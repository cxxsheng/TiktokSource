package X;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hMA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205110hMA {
    public static final <K, V> V LIZ(Map<K, V> map, K k, Function0<? extends V> valueBuilder) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(valueBuilder, "valueBuilder");
        V vInvoke = map.get(k);
        if (vInvoke == null) {
            vInvoke = valueBuilder.invoke();
            map.put(k, vInvoke);
        }
        Intrinsics.checkNotNull(vInvoke);
        return vInvoke;
    }
}
