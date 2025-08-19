package X;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMapBasedMultimap;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.185B, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C185B<K, V> extends AbstractMap<K, V> {
    public transient AnonymousClass1859 a;
    public transient AnonymousClass1853 b;

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        AnonymousClass1859 anonymousClass1859 = this.a;
        if (anonymousClass1859 == null) {
            AnonymousClass1859 anonymousClass18592 = new AnonymousClass1859((AbstractMapBasedMultimap.c) this);
            this.a = anonymousClass18592;
            return anonymousClass18592;
        }
        return anonymousClass1859;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        AnonymousClass1853 anonymousClass1853 = this.b;
        if (anonymousClass1853 == null) {
            AbstractCollection<V> abstractCollection = new AbstractCollection<V>(this) { // from class: X.1853
                public final Map<K, V> a;

                @Override // java.util.AbstractCollection, java.util.Collection
                public final void clear() {
                    this.a.clear();
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final boolean isEmpty() {
                    return this.a.isEmpty();
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final int size() {
                    return this.a.size();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
                public final Iterator<V> iterator() {
                    return new C185U(this.a.entrySet().iterator());
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final boolean contains(Object obj) {
                    return this.a.containsValue(obj);
                }

                {
                    Preconditions.checkNotNull(this);
                    this.a = this;
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final boolean remove(Object obj) {
                    try {
                        return super.remove(obj);
                    } catch (UnsupportedOperationException unused) {
                        for (Map.Entry<K, V> entry : this.a.entrySet()) {
                            if (Objects.equal(obj, entry.getValue())) {
                                this.a.remove(entry.getKey());
                                return true;
                            }
                        }
                        return false;
                    }
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final boolean removeAll(Collection<?> collection) {
                    try {
                        Preconditions.checkNotNull(collection);
                        return super.removeAll(collection);
                    } catch (UnsupportedOperationException unused) {
                        HashSet hashSet = new HashSet();
                        for (Map.Entry<K, V> entry : this.a.entrySet()) {
                            if (collection.contains(entry.getValue())) {
                                hashSet.add(entry.getKey());
                            }
                        }
                        return this.a.keySet().removeAll(hashSet);
                    }
                }

                @Override // java.util.AbstractCollection, java.util.Collection
                public final boolean retainAll(Collection<?> collection) {
                    try {
                        Preconditions.checkNotNull(collection);
                        return super.retainAll(collection);
                    } catch (UnsupportedOperationException unused) {
                        HashSet hashSet = new HashSet();
                        for (Map.Entry<K, V> entry : this.a.entrySet()) {
                            if (collection.contains(entry.getValue())) {
                                hashSet.add(entry.getKey());
                            }
                        }
                        return this.a.keySet().retainAll(hashSet);
                    }
                }
            };
            this.b = abstractCollection;
            return abstractCollection;
        }
        return anonymousClass1853;
    }
}
