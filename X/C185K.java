package X;

import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.Iterators;
import java.util.Collection;
import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: Add missing generic type declarations: [K] */
/* renamed from: X.185K, reason: invalid class name */
/* loaded from: classes39.dex */
public class C185K<K> extends AbstractMapBasedMultimap<K, V>.j implements NavigableSet<K> {
    public final /* synthetic */ AbstractMapBasedMultimap d;

    @Override // com.google.common.collect.AbstractMapBasedMultimap.j
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final NavigableMap<K, Collection<V>> LIZ() {
        return (NavigableMap) ((SortedMap) this.a);
    }

    @Override // java.util.NavigableSet
    public final Iterator<K> descendingIterator() {
        return ((AbstractMapBasedMultimap.e) descendingSet()).iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet<K> descendingSet() {
        return new C185K(this.d, LIZ().descendingMap());
    }

    @Override // java.util.NavigableSet
    public final K pollFirst() {
        return (K) Iterators.LIZLLL(iterator());
    }

    @Override // java.util.NavigableSet
    public final K pollLast() {
        return (K) Iterators.LIZLLL(descendingIterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractMapBasedMultimap.j, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractMapBasedMultimap.j, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }

    @Override // java.util.NavigableSet
    public final K ceiling(K k) {
        return LIZ().ceilingKey(k);
    }

    @Override // java.util.NavigableSet
    public final K floor(K k) {
        return LIZ().floorKey(k);
    }

    @Override // java.util.NavigableSet
    public final K higher(K k) {
        return LIZ().higherKey(k);
    }

    @Override // java.util.NavigableSet
    public final K lower(K k) {
        return LIZ().lowerKey(k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C185K(AbstractMapBasedMultimap abstractMapBasedMultimap, NavigableMap<K, Collection<V>> navigableMap) {
        super(navigableMap);
        this.d = abstractMapBasedMultimap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractMapBasedMultimap.j, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet<K> headSet(K k, boolean z) {
        return new C185K(this.d, LIZ().headMap(k, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet<K> tailSet(K k, boolean z) {
        return new C185K(this.d, LIZ().tailMap(k, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet<K> subSet(K k, boolean z, K k2, boolean z2) {
        return new C185K(this.d, LIZ().subMap(k, z, k2, z2));
    }
}
