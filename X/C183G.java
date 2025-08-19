package X;

import java.lang.reflect.Array;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: X.183G, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C183G<K, V> extends AbstractMap<K, V> {
    public static final /* synthetic */ int c = 0;
    public final List<Object> a;
    public final int b;

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.b;
    }

    /* renamed from: X.183G$c */
    public abstract class c<E> implements Set<E> {
        public abstract E LIZ(int i);

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<E> iterator() {
            return new Iterator<E>() { // from class: X.183F
                public int a;

                @Override // java.util.Iterator
                public final void remove() {
                    throw new UnsupportedOperationException();
                }

                @Override // java.util.Iterator
                public final boolean hasNext() {
                    if (this.a < C183G.this.a.size()) {
                        return true;
                    }
                    return false;
                }

                @Override // java.util.Iterator
                public final E next() {
                    if (hasNext()) {
                        E e = (E) this.b.LIZ(this.a);
                        this.a += 2;
                        return e;
                    }
                    throw new NoSuchElementException();
                }
            };
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return C183G.this.b;
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            Object[] objArr = new Object[C183G.this.b];
            int i = 0;
            int i2 = 0;
            while (i < C183G.this.a.size()) {
                objArr[i2] = LIZ(i);
                i += 2;
                i2++;
            }
            return objArr;
        }

        public c() {
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(E e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            if (collection == null) {
                return false;
            }
            if (collection.isEmpty()) {
                return true;
            }
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            if (tArr.length < C183G.this.b) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), C183G.this.b));
            }
            int i = 0;
            int i2 = 0;
            while (i < C183G.this.a.size()) {
                tArr[i2] = LIZ(i);
                i += 2;
                i2++;
            }
            return tArr;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return new C183G<K, V>.c<Map.Entry<K, V>>() { // from class: X.183H
            {
                super();
            }

            @Override // X.C183G.c
            public final Object LIZ(int i) {
                return new AbstractMap.SimpleImmutableEntry(this.b.a.get(i), this.b.LIZIZ(i + 1));
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean contains(Object obj) {
                int iLIZ;
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() == null || (iLIZ = this.b.LIZ(entry.getKey())) == -1) {
                        return false;
                    }
                    return this.b.LIZIZ(iLIZ + 1).equals(entry.getValue());
                }
                return false;
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        return new C183G<K, V>.c<K>() { // from class: X.183I
            {
                super();
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean contains(Object obj) {
                return this.b.containsKey(obj);
            }

            @Override // X.C183G.c
            public final K LIZ(int i) {
                return (K) this.b.a.get(i);
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        return new C183G<K, V>.c<V>() { // from class: X.183J
            {
                super();
            }

            @Override // java.util.Set, java.util.Collection
            public final boolean contains(Object obj) {
                return this.b.containsValue(obj);
            }

            @Override // X.C183G.c
            public final V LIZ(int i) {
                return (V) this.b.LIZIZ(i + 1);
            }
        };
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ReadOnlyArrayMap{");
        for (int i = 0; i < this.a.size(); i += 2) {
            sb.append(this.a.get(i));
            sb.append('=');
            sb.append(LIZIZ(i + 1));
            sb.append(',');
        }
        sb.setLength(sb.length() - 1);
        sb.append("}");
        return sb.toString();
    }

    public final V LIZIZ(int i) {
        return (V) this.a.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C183G(List<Object> list) {
        this.a = list;
        this.b = list.size() / 2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj == null || LIZ(obj) == -1) {
            return false;
        }
        return true;
    }

    public final int LIZ(Object obj) {
        for (int i = 0; i < this.a.size(); i += 2) {
            if (obj.equals(this.a.get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        for (int i = 0; i < this.a.size(); i += 2) {
            if (LIZIZ(i + 1).equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        int iLIZ;
        if (obj == null || (iLIZ = LIZ(obj)) == -1) {
            return null;
        }
        return LIZIZ(iLIZ + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }
}
