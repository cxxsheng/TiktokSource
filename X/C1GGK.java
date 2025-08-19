package X;

import com.google.common.cache.LocalCache;

/* renamed from: X.1GGK, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GGK<K, V> extends C1GGJ<K, V> {
    public final K a;
    public final int b;
    public final C1GGV<K, V> c;
    public volatile C1GG8<K, V> d = LocalCache.x;

    @Override // X.C1GGJ, X.C1GGV
    public final int getHash() {
        return this.b;
    }

    @Override // X.C1GGJ, X.C1GGV
    public final K getKey() {
        return this.a;
    }

    @Override // X.C1GGJ, X.C1GGV
    public final C1GGV<K, V> getNext() {
        return this.c;
    }

    @Override // X.C1GGJ, X.C1GGV
    public final C1GG8<K, V> getValueReference() {
        return this.d;
    }

    @Override // X.C1GGJ, X.C1GGV
    public final void setValueReference(C1GG8<K, V> c1gg8) {
        this.d = c1gg8;
    }

    public C1GGK(K k, int i, C1GGV<K, V> c1ggv) {
        this.a = k;
        this.b = i;
        this.c = c1ggv;
    }
}
