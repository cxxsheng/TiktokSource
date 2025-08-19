package X;

import X.C1I7O;

/* renamed from: X.1I7N, reason: invalid class name */
/* loaded from: classes49.dex */
public abstract class C1I7N<K, V, E extends C1I7O<K, V, E>> implements C1I7O<K, V, E> {
    public final K a;
    public final int b;
    public final E c;

    @Override // X.C1I7O
    public final int getHash() {
        return this.b;
    }

    @Override // X.C1I7O
    public final K getKey() {
        return this.a;
    }

    @Override // X.C1I7O
    public final E getNext() {
        return this.c;
    }

    public C1I7N(K k, int i, E e) {
        this.a = k;
        this.b = i;
        this.c = e;
    }
}
