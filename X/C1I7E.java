package X;

import java.lang.ref.ReferenceQueue;

/* renamed from: X.1I7E, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I7E<K, V> extends C1I7G<K, V, C1I7E<K, V>> {
    public volatile V c;

    @Override // X.C1I7O
    public final V getValue() {
        return this.c;
    }

    public C1I7E(ReferenceQueue<K> referenceQueue, K k, int i, C1I7E<K, V> c1i7e) {
        super(referenceQueue, k, i, c1i7e);
    }
}
