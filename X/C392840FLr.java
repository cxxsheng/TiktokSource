package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;

/* renamed from: X.0FLr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392840FLr<T> implements List<T>, KMutableList {
    public final List<T> a;
    public final int b;
    public int c;

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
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
        return this.c - this.b;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        if (this.c == this.b) {
            return true;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i = this.c - 1;
        int i2 = this.b;
        if (i2 <= i) {
            while (true) {
                this.a.remove(i);
                if (i == i2) {
                    break;
                } else {
                    i--;
                }
            }
        }
        this.c = this.b;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T t2) {
        List<T> list = this.a;
        int i = this.c;
        this.c = i + 1;
        list.add(i, t2);
        return true;
    }

    @Override // java.util.List
    public final T get(int i) {
        C392880FLv.LIZ(this, i);
        return this.a.get(i + this.b);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i) {
        return new C392850FLs(this, i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.c;
        for (int i2 = this.b; i2 < i; i2++) {
            if (Intrinsics.areEqual(this.a.get(i2), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i = this.c;
        for (int i2 = this.b; i2 < i; i2++) {
            if (Intrinsics.areEqual(this.a.get(i2), obj)) {
                return i2 - this.b;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i = this.c - 1;
        int i2 = this.b;
        if (i2 <= i) {
            while (!Intrinsics.areEqual(this.a.get(i), obj)) {
                if (i != i2) {
                    i--;
                } else {
                    return -1;
                }
            }
            return i - this.b;
        }
        return -1;
    }

    @Override // java.util.List
    public final T remove(int i) {
        C392880FLv.LIZ(this, i);
        this.c--;
        return this.a.remove(i + this.b);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        int i = this.c;
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        if (i != this.c) {
            return true;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        this.a.addAll(this.c, collection);
        this.c += collection.size();
        if (collection.size() > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i = this.c;
        for (int i2 = this.b; i2 < i; i2++) {
            if (Intrinsics.areEqual(this.a.get(i2), obj)) {
                this.a.remove(i2);
                this.c--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        int i = this.c;
        int i2 = i - 1;
        int i3 = this.b;
        if (i3 <= i2) {
            while (true) {
                if (!collection.contains(this.a.get(i2))) {
                    this.a.remove(i2);
                    this.c--;
                }
                if (i2 == i3) {
                    break;
                }
                i2--;
            }
        }
        if (i != this.c) {
            return true;
        }
        return false;
    }

    @Override // java.util.List
    public final T set(int i, T t2) {
        C392880FLv.LIZ(this, i);
        return this.a.set(i + this.b, t2);
    }

    @Override // java.util.List
    public final List<T> subList(int i, int i2) {
        C392880FLv.LIZIZ(this, i, i2);
        return new C392840FLr(this, i, i2);
    }

    @Override // java.util.List
    public final void add(int i, T t2) {
        this.a.add(i + this.b, t2);
        this.c++;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends T> collection) {
        this.a.addAll(i + this.b, collection);
        this.c += collection.size();
        if (collection.size() > 0) {
            return true;
        }
        return false;
    }

    public C392840FLr(List<T> list, int i, int i2) {
        this.a = list;
        this.b = i;
        this.c = i2;
    }
}
