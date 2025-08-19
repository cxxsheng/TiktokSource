package X;

import com.google.common.collect.HashBiMap;
import java.util.AbstractSet;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: X.1I4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2381561I4p<K, V, T> extends AbstractSet<T> {
    public final HashBiMap<K, V> a;

    public abstract T LIZ(int i);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<T> iterator() {
        return new Iterator<T>() { // from class: X.1I4q
            public int a;
            public int b;
            public int c;
            public int d;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                if (this.e.a.modCount == this.c) {
                    if (this.a != -2 && this.d > 0) {
                        return true;
                    }
                    return false;
                }
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public final T next() {
                if (hasNext()) {
                    T t2 = (T) this.e.LIZ(this.a);
                    int i = this.a;
                    this.b = i;
                    this.a = this.e.a.nextInInsertionOrder[i];
                    this.d--;
                    return t2;
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public final void remove() {
                boolean z;
                if (this.e.a.modCount == this.c) {
                    if (this.b != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C185E.LIZJ(z);
                    this.e.a.removeEntry(this.b);
                    int i = this.a;
                    HashBiMap<K, V> hashBiMap = this.e.a;
                    if (i == hashBiMap.size) {
                        this.a = this.b;
                    }
                    this.b = -1;
                    this.c = hashBiMap.modCount;
                    return;
                }
                throw new ConcurrentModificationException();
            }

            {
                HashBiMap<K, V> hashBiMap = this.e.a;
                this.a = hashBiMap.firstInInsertionOrder;
                this.b = -1;
                this.c = hashBiMap.modCount;
                this.d = hashBiMap.size;
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.size;
    }

    public AbstractC2381561I4p(HashBiMap<K, V> hashBiMap) {
        this.a = hashBiMap;
    }
}
