package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;

/* renamed from: X.0FLq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392830FLq<T> implements List<T>, KMutableList {
    public final C392820FLp<T> a;

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.a.LJFF();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.a.LJIIIZ();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return new C392850FLs(this, 0);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return new C392850FLs(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.a.c;
    }

    public C392830FLq(C392820FLp<T> c392820FLp) {
        this.a = c392820FLp;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T t2) {
        this.a.LIZIZ(t2);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.a.LJI(obj);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.a.LJIIIIZZ(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.a.LJIIJJI(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        C392820FLp<T> c392820FLp = this.a;
        return c392820FLp.LIZLLL(c392820FLp.c, collection);
    }

    @Override // java.util.List
    public final T get(int i) {
        C392880FLv.LIZ(this, i);
        return this.a.a[i];
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i) {
        return new C392850FLs(this, i);
    }

    @Override // java.util.List
    public final T remove(int i) {
        C392880FLv.LIZ(this, i);
        return this.a.LJIIL(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> collection) {
        C392820FLp<T> c392820FLp = this.a;
        c392820FLp.getClass();
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!c392820FLp.LJI(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        C392820FLp<T> c392820FLp = this.a;
        int i = c392820FLp.c;
        if (i <= 0) {
            return -1;
        }
        int i2 = i - 1;
        T[] tArr = c392820FLp.a;
        while (!Intrinsics.areEqual(obj, tArr[i2])) {
            i2--;
            if (i2 < 0) {
                return -1;
            }
        }
        return i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        C392820FLp<T> c392820FLp = this.a;
        c392820FLp.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i = c392820FLp.c;
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            c392820FLp.LJIIJJI(it.next());
        }
        if (i == c392820FLp.c) {
            return false;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        C392820FLp<T> c392820FLp = this.a;
        int i = c392820FLp.c;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(c392820FLp.a[i2])) {
                c392820FLp.LJIIL(i2);
            }
        }
        if (i != c392820FLp.c) {
            return true;
        }
        return false;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends T> collection) {
        return this.a.LIZLLL(i, collection);
    }

    @Override // java.util.List
    public final void add(int i, T t2) {
        this.a.LIZ(i, t2);
    }

    @Override // java.util.List
    public final T set(int i, T t2) {
        C392880FLv.LIZ(this, i);
        return this.a.LJIILJJIL(i, t2);
    }

    @Override // java.util.List
    public final List<T> subList(int i, int i2) {
        C392880FLv.LIZIZ(this, i, i2);
        return new C392840FLr(this, i, i2);
    }
}
