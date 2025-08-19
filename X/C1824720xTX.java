package X;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.0xTX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824720xTX<E> extends AbstractSet<E> implements Set<E> {
    public static final Object b = new Object();
    public final ConcurrentMap<E, Object> a = new ConcurrentHashMap();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        ((ConcurrentHashMap) this.a).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return ((ConcurrentHashMap) this.a).isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        return ((ConcurrentHashMap) this.a).keySet().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return ((ConcurrentHashMap) this.a).size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(E e) {
        if (((ConcurrentHashMap) this.a).put(e, b) == null) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return ((ConcurrentHashMap) this.a).containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (((ConcurrentHashMap) this.a).remove(obj) == b) {
            return true;
        }
        return false;
    }
}
