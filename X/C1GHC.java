package X;

import java.lang.ref.ReferenceQueue;

/* renamed from: X.1GHC, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GHC<K, V> extends C1GH6<K, V> {
    public final int b;

    @Override // X.C1GH6, X.C1GH4
    public final int getWeight() {
        return this.b;
    }

    @Override // X.C1GH6, X.C1GH4
    public final C1GH4<K, V> LIZIZ(ReferenceQueue<V> referenceQueue, V v, C1GH7<K, V> c1gh7) {
        return new C1GHC(this.b, c1gh7, v, referenceQueue);
    }

    public C1GHC(int i, C1GH7 c1gh7, Object obj, ReferenceQueue referenceQueue) {
        super(referenceQueue, obj, c1gh7);
        this.b = i;
    }
}
