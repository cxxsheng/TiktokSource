package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes39.dex */
public class RenamedArrayMap<K, V> extends RenamedSimpleArrayMap<K, V> implements Map<K, V> {
    public RenamedArrayMap<K, V>.EntrySet mEntrySet;
    public RenamedArrayMap<K, V>.KeySet mKeySet;
    public RenamedArrayMap<K, V>.ValueCollection mValues;

    public RenamedArrayMap() {
    }

    public final class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new MapIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RenamedArrayMap.this.size();
        }

        public EntrySet() {
        }
    }

    public final class KeySet implements Set<K> {
        @Override // java.util.Set, java.util.Collection
        public void clear() {
            RenamedArrayMap.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return RenamedArrayMap.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new KeyIterator();
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return RenamedArrayMap.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode;
            int i = 0;
            for (int size = RenamedArrayMap.this.size() - 1; size >= 0; size--) {
                K kKeyAt = RenamedArrayMap.this.keyAt(size);
                if (kKeyAt == null) {
                    iHashCode = 0;
                } else {
                    iHashCode = kKeyAt.hashCode();
                }
                i += iHashCode;
            }
            return i;
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            int size = RenamedArrayMap.this.size();
            Object[] objArr = new Object[size];
            for (int i = 0; i < size; i++) {
                objArr[i] = RenamedArrayMap.this.keyAt(i);
            }
            return objArr;
        }

        public KeySet() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return RenamedArrayMap.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return RenamedArrayMap.this.containsAll(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return RenamedArrayMap.equalsSetHelper(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return RenamedArrayMap.this.removeAll(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return RenamedArrayMap.this.retainAll(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iIndexOfKey = RenamedArrayMap.this.indexOfKey(obj);
            if (iIndexOfKey >= 0) {
                RenamedArrayMap.this.removeAt(iIndexOfKey);
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            int size = size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i = 0; i < size; i++) {
                tArr[i] = RenamedArrayMap.this.keyAt(i);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }
    }

    public final class MapIterator implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {
        public int mEnd;
        public boolean mEntryValid;
        public int mIndex = -1;

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            next();
            return this;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.mIndex < this.mEnd) {
                return true;
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.mEntryValid) {
                return RenamedArrayMap.this.keyAt(this.mIndex);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.mEntryValid) {
                return RenamedArrayMap.this.valueAt(this.mIndex);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (hasNext()) {
                this.mIndex++;
                this.mEntryValid = true;
                return this;
            }
            throw new NoSuchElementException();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getKey());
            sb.append("=");
            sb.append(getValue());
            return StringBuilderCache.release(sb);
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int iHashCode;
            if (this.mEntryValid) {
                K kKeyAt = RenamedArrayMap.this.keyAt(this.mIndex);
                V vValueAt = RenamedArrayMap.this.valueAt(this.mIndex);
                int iHashCode2 = 0;
                if (kKeyAt == null) {
                    iHashCode = 0;
                } else {
                    iHashCode = kKeyAt.hashCode();
                }
                if (vValueAt != null) {
                    iHashCode2 = vValueAt.hashCode();
                }
                return iHashCode ^ iHashCode2;
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.mEntryValid) {
                RenamedArrayMap.this.removeAt(this.mIndex);
                this.mIndex--;
                this.mEnd--;
                this.mEntryValid = false;
                return;
            }
            throw new IllegalStateException();
        }

        public MapIterator() {
            this.mEnd = RenamedArrayMap.this.size() - 1;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.mEntryValid) {
                return RenamedArrayMap.this.setValueAt(this.mIndex, v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this.mEntryValid) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!ContainerHelpersKt.equal(entry.getKey(), RenamedArrayMap.this.keyAt(this.mIndex)) || !ContainerHelpersKt.equal(entry.getValue(), RenamedArrayMap.this.valueAt(this.mIndex))) {
                    return false;
                }
                return true;
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
    }

    public final class ValueCollection implements Collection<V> {
        @Override // java.util.Collection
        public void clear() {
            RenamedArrayMap.this.clear();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return RenamedArrayMap.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new ValueIterator();
        }

        @Override // java.util.Collection
        public int size() {
            return RenamedArrayMap.this.size();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            int size = RenamedArrayMap.this.size();
            Object[] objArr = new Object[size];
            for (int i = 0; i < size; i++) {
                objArr[i] = RenamedArrayMap.this.valueAt(i);
            }
            return objArr;
        }

        public ValueCollection() {
        }

        @Override // java.util.Collection
        public boolean add(V v) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            if (RenamedArrayMap.this.__restricted$indexOfValue(obj) >= 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int i__restricted$indexOfValue = RenamedArrayMap.this.__restricted$indexOfValue(obj);
            if (i__restricted$indexOfValue >= 0) {
                RenamedArrayMap.this.removeAt(i__restricted$indexOfValue);
                return true;
            }
            return false;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int size = RenamedArrayMap.this.size();
            int i = 0;
            boolean z = false;
            while (i < size) {
                if (collection.contains(RenamedArrayMap.this.valueAt(i))) {
                    RenamedArrayMap.this.removeAt(i);
                    i--;
                    size--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int size = RenamedArrayMap.this.size();
            int i = 0;
            boolean z = false;
            while (i < size) {
                if (!collection.contains(RenamedArrayMap.this.valueAt(i))) {
                    RenamedArrayMap.this.removeAt(i);
                    i--;
                    size--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            int size = size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i = 0; i < size; i++) {
                tArr[i] = RenamedArrayMap.this.valueAt(i);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        RenamedArrayMap<K, V>.EntrySet entrySet = this.mEntrySet;
        if (entrySet == null) {
            RenamedArrayMap<K, V>.EntrySet entrySet2 = new EntrySet();
            this.mEntrySet = entrySet2;
            return entrySet2;
        }
        return entrySet;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        RenamedArrayMap<K, V>.KeySet keySet = this.mKeySet;
        if (keySet == null) {
            RenamedArrayMap<K, V>.KeySet keySet2 = new KeySet();
            this.mKeySet = keySet2;
            return keySet2;
        }
        return keySet;
    }

    @Override // java.util.Map
    public Collection<V> values() {
        RenamedArrayMap<K, V>.ValueCollection valueCollection = this.mValues;
        if (valueCollection == null) {
            RenamedArrayMap<K, V>.ValueCollection valueCollection2 = new ValueCollection();
            this.mValues = valueCollection2;
            return valueCollection2;
        }
        return valueCollection;
    }

    public final class KeyIterator extends IndexBasedArrayIterator<K> {
        @Override // androidx.collection.IndexBasedArrayIterator
        public K elementAt(int i) {
            return RenamedArrayMap.this.keyAt(i);
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        public void removeAt(int i) {
            RenamedArrayMap.this.removeAt(i);
        }

        public KeyIterator() {
            super(RenamedArrayMap.this.size());
        }
    }

    public final class ValueIterator extends IndexBasedArrayIterator<V> {
        @Override // androidx.collection.IndexBasedArrayIterator
        public V elementAt(int i) {
            return RenamedArrayMap.this.valueAt(i);
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        public void removeAt(int i) {
            RenamedArrayMap.this.removeAt(i);
        }

        public ValueIterator() {
            super(RenamedArrayMap.this.size());
        }
    }

    public RenamedArrayMap(RenamedSimpleArrayMap renamedSimpleArrayMap) {
        super(renamedSimpleArrayMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.RenamedSimpleArrayMap, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.RenamedSimpleArrayMap, java.util.Map
    public boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.RenamedSimpleArrayMap, java.util.Map
    public V get(Object obj) {
        return (V) super.get(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.RenamedSimpleArrayMap, java.util.Map
    public V remove(Object obj) {
        return (V) super.remove(obj);
    }

    public RenamedArrayMap(int i) {
        super(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean removeAll(Collection<?> collection) {
        int size = size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        if (size != size()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        ensureCapacity(size() + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public boolean retainAll(Collection<?> collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(keyAt(size2))) {
                removeAt(size2);
            }
        }
        if (size != size()) {
            return true;
        }
        return false;
    }

    public static <T> boolean equalsSetHelper(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }
}
