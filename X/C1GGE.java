package X;

import java.lang.ref.ReferenceQueue;

/* renamed from: X.1GGE, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GGE<K, V> extends C1GGD<K, V> {
    public final int b;

    @Override // X.C1GGD, X.C1GG8
    public final int getWeight() {
        return this.b;
    }

    @Override // X.C1GGD, X.C1GG8
    public final C1GG8<K, V> LIZLLL(ReferenceQueue<V> referenceQueue, V v, C1GGV<K, V> c1ggv) {
        return new C1GGE(this.b, c1ggv, v, referenceQueue);
    }

    public C1GGE(int i, C1GGV c1ggv, Object obj, ReferenceQueue referenceQueue) {
        super(referenceQueue, obj, c1ggv);
        this.b = i;
    }
}
