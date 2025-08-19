package X;

import java.lang.ref.ReferenceQueue;

/* renamed from: X.1GHD, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GHD<K, V> extends C1GH5<K, V> {
    public final int b;

    @Override // X.C1GH5, X.C1GH4
    public final int getWeight() {
        return this.b;
    }

    @Override // X.C1GH5, X.C1GH4
    public final C1GH4<K, V> LIZIZ(ReferenceQueue<V> referenceQueue, V v, C1GH7<K, V> c1gh7) {
        return new C1GHD(this.b, c1gh7, v, referenceQueue);
    }

    public C1GHD(int i, C1GH7 c1gh7, Object obj, ReferenceQueue referenceQueue) {
        super(referenceQueue, obj, c1gh7);
        this.b = i;
    }
}
