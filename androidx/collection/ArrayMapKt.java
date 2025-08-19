package androidx.collection;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ArrayMapKt {
    public static final <K, V> RenamedArrayMap<K, V> arrayMapOf() {
        return new RenamedArrayMap<>();
    }

    public static final <K, V> RenamedArrayMap<K, V> arrayMapOf(Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        RenamedArrayMap<K, V> renamedArrayMap = new RenamedArrayMap<>(pairs.length);
        for (Pair<? extends K, ? extends V> pair : pairs) {
            renamedArrayMap.put(pair.getFirst(), pair.getSecond());
        }
        return renamedArrayMap;
    }
}
