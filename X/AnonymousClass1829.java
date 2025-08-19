package X;

import java.util.Set;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.markers.KMutableSet;

/* renamed from: X.1829, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class AnonymousClass1829<K, V, E> implements Set<E>, KMutableSet {
    public final C1ILX<K, V> a;

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.a.size();
    }

    public AnonymousClass1829(C1ILX<K, V> c1ilx) {
        this.a = c1ilx;
    }
}
