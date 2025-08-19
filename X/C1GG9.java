package X;

import java.lang.ref.ReferenceQueue;

/* renamed from: X.1GG9, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GG9<K, V> implements C1GG8<K, V> {
    public final V a;

    @Override // X.C1GG8
    public final C1GGV<K, V> LIZ() {
        return null;
    }

    @Override // X.C1GG8
    public final void LIZIZ(V v) {
    }

    @Override // X.C1GG8
    public final C1GG8<K, V> LIZLLL(ReferenceQueue<V> referenceQueue, V v, C1GGV<K, V> c1ggv) {
        return this;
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
    public final V LIZJ() {
        return this.a;
    }

    @Override // X.C1GG8
    public final V get() {
        return this.a;
    }

    public C1GG9(V v) {
        this.a = v;
    }
}
