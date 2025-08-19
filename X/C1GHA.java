package X;

import java.lang.ref.ReferenceQueue;

/* renamed from: X.1GHA, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GHA<K, V> implements C1GH4<K, V> {
    public final V a;

    @Override // X.C1GH4
    public final C1GH7<K, V> LIZ() {
        return null;
    }

    @Override // X.C1GH4
    public final C1GH4<K, V> LIZIZ(ReferenceQueue<V> referenceQueue, V v, C1GH7<K, V> c1gh7) {
        return this;
    }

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
    public final V get() {
        return this.a;
    }

    public C1GHA(V v) {
        this.a = v;
    }
}
