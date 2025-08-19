package X;

import com.bytedance.jedi.model.guava.cache.LocalCache;

/* renamed from: X.1GHB, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GHB<K, V> extends C1GHH<K, V> {
    public final K a;
    public final int b;
    public final C1GH7<K, V> c;
    public volatile C1GH4<K, V> d = LocalCache.v;

    @Override // X.C1GHH, X.C1GH7
    public final int getHash() {
        return this.b;
    }

    @Override // X.C1GHH, X.C1GH7
    public final K getKey() {
        return this.a;
    }

    @Override // X.C1GHH, X.C1GH7
    public final C1GH7<K, V> getNext() {
        return this.c;
    }

    @Override // X.C1GHH, X.C1GH7
    public final C1GH4<K, V> getValueReference() {
        return this.d;
    }

    @Override // X.C1GHH, X.C1GH7
    public final void setValueReference(C1GH4<K, V> c1gh4) {
        this.d = c1gh4;
    }

    public C1GHB(K k, int i, C1GH7<K, V> c1gh7) {
        this.a = k;
        this.b = i;
        this.c = c1gh7;
    }
}
