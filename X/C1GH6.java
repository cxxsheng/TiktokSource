package X;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: X.1GH6, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GH6<K, V> extends WeakReference<V> implements C1GH4<K, V> {
    public final C1GH7<K, V> a;

    @Override // X.C1GH4
    public final void LIZJ() {
    }

    @Override // X.C1GH4
    public int getWeight() {
        return 1;
    }

    @Override // X.C1GH4
    public final boolean isActive() {
        return true;
    }

    @Override // X.C1GH4
    public final void isLoading() {
    }

    @Override // X.C1GH4
    public final C1GH7<K, V> LIZ() {
        return this.a;
    }

    public C1GH6(ReferenceQueue<V> referenceQueue, V v, C1GH7<K, V> c1gh7) {
        super(v, referenceQueue);
        this.a = c1gh7;
    }

    @Override // X.C1GH4
    public C1GH4<K, V> LIZIZ(ReferenceQueue<V> referenceQueue, V v, C1GH7<K, V> c1gh7) {
        return new C1GH6(referenceQueue, v, c1gh7);
    }
}
