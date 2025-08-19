package X;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMapBasedMultiset;
import com.google.common.collect.Iterators;
import com.google.common.collect.Multisets;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.185y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC212711185y<E> extends AbstractCollection<E> implements InterfaceC212708185v<E> {
    public transient Set<E> a;
    public transient Set<InterfaceC212706185t<E>> b;

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract void clear();

    public abstract int distinctElements();

    public abstract Iterator<E> elementIterator();

    public abstract Iterator<InterfaceC212706185t<E>> entryIterator();

    public Set<E> createElementSet() {
        return new AnonymousClass1860(this);
    }

    public Set<InterfaceC212706185t<E>> createEntrySet() {
        return new C212710185x(this);
    }

    public Set<E> elementSet() {
        Set<E> set = this.a;
        if (set == null) {
            Set<E> setCreateElementSet = createElementSet();
            this.a = setCreateElementSet;
            return setCreateElementSet;
        }
        return set;
    }

    @Override // X.InterfaceC212708185v
    public Set<InterfaceC212706185t<E>> entrySet() {
        Set<InterfaceC212706185t<E>> set = this.b;
        if (set == null) {
            Set<InterfaceC212706185t<E>> setCreateEntrySet = createEntrySet();
            this.b = setCreateEntrySet;
            return setCreateEntrySet;
        }
        return set;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        return Multisets.LIZ(this, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E e) {
        add(e, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, X.InterfaceC212708185v
    public boolean contains(Object obj) {
        if (count(obj) > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, X.InterfaceC212708185v
    public final boolean remove(Object obj) {
        if (remove(obj, 1) > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        if (collection instanceof InterfaceC212708185v) {
            collection = ((InterfaceC212708185v) collection).elementSet();
        }
        return elementSet().removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        Preconditions.checkNotNull(collection);
        if (collection instanceof InterfaceC212708185v) {
            collection = ((InterfaceC212708185v) collection).elementSet();
        }
        return elementSet().retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        Preconditions.checkNotNull(this);
        Preconditions.checkNotNull(collection);
        if (collection instanceof InterfaceC212708185v) {
            InterfaceC212708185v interfaceC212708185v = (InterfaceC212708185v) collection;
            if (interfaceC212708185v instanceof AbstractMapBasedMultiset) {
                AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) interfaceC212708185v;
                if (abstractMapBasedMultiset.isEmpty()) {
                    return false;
                }
                abstractMapBasedMultiset.addTo(this);
            } else {
                if (interfaceC212708185v.isEmpty()) {
                    return false;
                }
                for (InterfaceC212706185t<E> interfaceC212706185t : interfaceC212708185v.entrySet()) {
                    add(interfaceC212706185t.getElement(), interfaceC212706185t.getCount());
                }
            }
            return true;
        }
        if (collection.isEmpty()) {
            return false;
        }
        return Iterators.LIZ(this, collection.iterator());
    }

    @Override // X.InterfaceC212708185v
    public int add(E e, int i) {
        throw new UnsupportedOperationException();
    }

    public int remove(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // X.InterfaceC212708185v
    public int setCount(E e, int i) {
        C185E.LIZIZ(i, "count");
        int iCount = count(e);
        int i2 = i - iCount;
        if (i2 > 0) {
            add(e, i2);
        } else if (i2 < 0) {
            remove(e, -i2);
            return iCount;
        }
        return iCount;
    }

    @Override // X.InterfaceC212708185v
    public boolean setCount(E e, int i, int i2) {
        C185E.LIZIZ(i, "oldCount");
        C185E.LIZIZ(i2, "newCount");
        if (count(e) == i) {
            setCount(e, i2);
            return true;
        }
        return false;
    }
}
