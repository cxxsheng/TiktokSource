package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C899303Wq {
    public static final <K, V> void LIZ(Map<K, V> map, K k, V v) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (v != null) {
            map.put(k, v);
        }
    }
}
