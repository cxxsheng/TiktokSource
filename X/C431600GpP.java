package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GpP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431600GpP<K, V> {
    public final ConcurrentHashMap<K, V> LIZ;
    public final int LIZIZ;

    public final String toString() {
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C431600GpP() {
        ConcurrentHashMap<K, V> concurrentHashMap = new ConcurrentHashMap<>();
        this.LIZ = concurrentHashMap;
        this.LIZIZ = concurrentHashMap.size();
    }

    public final void LIZ(K k, V v) {
        K next;
        if (this.LIZ.size() >= 20 && (next = this.LIZ.keySet().iterator().next()) != null) {
            this.LIZ.remove(next);
        }
        this.LIZ.put(k, v);
    }
}
