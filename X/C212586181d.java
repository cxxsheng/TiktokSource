package X;

import java.util.Iterator;
import java.util.Map;

/* renamed from: X.181d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212586181d<K, V> extends AbstractC212587181e<Map.Entry<K, V>, K, V> {
    public final C181Z<K, V> a;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.clear();
    }

    @Override // kotlin.collections.AbstractMutableSet
    public final int getSize() {
        return this.a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new AnonymousClass1885(this.a);
    }

    public C212586181d(C181Z<K, V> c181z) {
        this.a = c181z;
    }

    @Override // kotlin.collections.AbstractMutableSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }
}
