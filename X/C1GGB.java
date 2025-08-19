package X;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;

/* renamed from: X.1GGB, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GGB<K, V> extends SoftReference<V> implements C1GG8<K, V> {
    public final C1GGV<K, V> a;

    @Override // X.C1GG8
    public final void LIZIZ(V v) {
    }

    @Override // X.C1GG8
    public int getWeight() {
        return 1;
    }

    @Override // X.C1GG8
    public final boolean isActive() {
        return true;
    }

    @Override // X.C1GG8
    public final boolean isLoading() {
        return false;
    }

    @Override // X.C1GG8
    public final C1GGV<K, V> LIZ() {
        return this.a;
    }

    @Override // X.C1GG8
    public final V LIZJ() {
        return get();
    }

    public C1GGB(ReferenceQueue<V> referenceQueue, V v, C1GGV<K, V> c1ggv) {
        super(v, referenceQueue);
        this.a = c1ggv;
    }

    @Override // X.C1GG8
    public C1GG8<K, V> LIZLLL(ReferenceQueue<V> referenceQueue, V v, C1GGV<K, V> c1ggv) {
        return new C1GGB(referenceQueue, v, c1ggv);
    }
}
