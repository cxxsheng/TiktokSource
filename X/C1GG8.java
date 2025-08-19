package X;

import java.lang.ref.ReferenceQueue;

/* renamed from: X.1GG8, reason: invalid class name */
/* loaded from: classes47.dex */
public interface C1GG8<K, V> {
    C1GGV<K, V> LIZ();

    void LIZIZ(V v);

    V LIZJ();

    C1GG8<K, V> LIZLLL(ReferenceQueue<V> referenceQueue, V v, C1GGV<K, V> c1ggv);

    V get();

    int getWeight();

    boolean isActive();

    boolean isLoading();
}
