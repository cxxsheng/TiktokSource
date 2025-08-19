package X;

import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.ImmutableEntry;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* renamed from: X.185J, reason: invalid class name */
/* loaded from: classes39.dex */
public class C185J<K, V> extends AbstractMapBasedMultimap<K, V>.i implements NavigableMap<K, Collection<V>> {
    public final /* synthetic */ AbstractMapBasedMultimap g;

    @Override // com.google.common.collect.AbstractMapBasedMultimap.i
    /* renamed from: LIZJ */
    public final SortedSet keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap.i
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    public final NavigableMap<K, Collection<V>> LIZLLL() {
        return (NavigableMap) ((SortedMap) this.c);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap.i, com.google.common.collect.AbstractMapBasedMultimap.c, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public final Set keySet() {
        return super.keySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableSet<K> navigableKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap.i
    public final SortedSet LIZIZ() {
        return new C185K(this.g, LIZLLL());
    }

    @Override // java.util.NavigableMap
    public final NavigableSet<K> descendingKeySet() {
        return ((C185J) descendingMap()).navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap<K, Collection<V>> descendingMap() {
        return new C185J(this.g, LIZLLL().descendingMap());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry<K, Collection<V>> pollFirstEntry() {
        return LJ(entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry<K, Collection<V>> firstEntry() {
        Map.Entry<K, Collection<V>> entryFirstEntry = LIZLLL().firstEntry();
        if (entryFirstEntry == null) {
            return null;
        }
        return LIZ(entryFirstEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry<K, Collection<V>> lastEntry() {
        Map.Entry<K, Collection<V>> entryLastEntry = LIZLLL().lastEntry();
        if (entryLastEntry == null) {
            return null;
        }
        return LIZ(entryLastEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry<K, Collection<V>> pollLastEntry() {
        return LJ(((C185B) descendingMap()).entrySet().iterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractMapBasedMultimap.i, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractMapBasedMultimap.i, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.NavigableMap
    public final K ceilingKey(K k) {
        return LIZLLL().ceilingKey(k);
    }

    @Override // java.util.NavigableMap
    public final K floorKey(K k) {
        return LIZLLL().floorKey(k);
    }

    @Override // java.util.NavigableMap
    public final K higherKey(K k) {
        return LIZLLL().higherKey(k);
    }

    @Override // java.util.NavigableMap
    public final K lowerKey(K k) {
        return LIZLLL().lowerKey(k);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry<K, Collection<V>> ceilingEntry(K k) {
        Map.Entry<K, Collection<V>> entryCeilingEntry = LIZLLL().ceilingEntry(k);
        if (entryCeilingEntry == null) {
            return null;
        }
        return LIZ(entryCeilingEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry<K, Collection<V>> floorEntry(K k) {
        Map.Entry<K, Collection<V>> entryFloorEntry = LIZLLL().floorEntry(k);
        if (entryFloorEntry == null) {
            return null;
        }
        return LIZ(entryFloorEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry<K, Collection<V>> higherEntry(K k) {
        Map.Entry<K, Collection<V>> entryHigherEntry = LIZLLL().higherEntry(k);
        if (entryHigherEntry == null) {
            return null;
        }
        return LIZ(entryHigherEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry<K, Collection<V>> lowerEntry(K k) {
        Map.Entry<K, Collection<V>> entryLowerEntry = LIZLLL().lowerEntry(k);
        if (entryLowerEntry == null) {
            return null;
        }
        return LIZ(entryLowerEntry);
    }

    public final Map.Entry<K, Collection<V>> LJ(Iterator<Map.Entry<K, Collection<V>>> it) {
        if (!it.hasNext()) {
            return null;
        }
        Map.Entry<K, Collection<V>> next = it.next();
        Collection<V> collectionCreateCollection = this.g.createCollection();
        collectionCreateCollection.addAll(next.getValue());
        it.remove();
        return new ImmutableEntry(next.getKey(), this.g.unmodifiableCollectionSubclass(collectionCreateCollection));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C185J(AbstractMapBasedMultimap abstractMapBasedMultimap, NavigableMap<K, Collection<V>> navigableMap) {
        super(navigableMap);
        this.g = abstractMapBasedMultimap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractMapBasedMultimap.i, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap<K, Collection<V>> headMap(K k, boolean z) {
        return new C185J(this.g, LIZLLL().headMap(k, z));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap<K, Collection<V>> tailMap(K k, boolean z) {
        return new C185J(this.g, LIZLLL().tailMap(k, z));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap<K, Collection<V>> subMap(K k, boolean z, K k2, boolean z2) {
        return new C185J(this.g, LIZLLL().subMap(k, z, k2, z2));
    }
}
