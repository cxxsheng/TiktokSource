package X;

import android.app.Application;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;

/* renamed from: X.0ie2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254630ie2 implements List<C1254150idG>, KMutableList {
    public final List<C1254150idG> a = new ArrayList();

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends C1254150idG> collection) {
        return this.a.addAll(i, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends C1254150idG> collection) {
        return this.a.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> collection) {
        return this.a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<C1254150idG> iterator() {
        return this.a.iterator();
    }

    @Override // java.util.List
    public final ListIterator<C1254150idG> listIterator() {
        return this.a.listIterator();
    }

    @Override // java.util.List
    public final ListIterator<C1254150idG> listIterator(int i) {
        return this.a.listIterator(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        return this.a.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        return this.a.retainAll(collection);
    }

    @Override // java.util.List
    public final List<C1254150idG> subList(int i, int i2) {
        return this.a.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.a.size();
    }

    public C1254630ie2(int i) {
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        return this.a.add(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof C1254150idG) {
            return this.a.contains(obj);
        }
        return false;
    }

    @Override // java.util.List
    public final C1254150idG get(int i) {
        C1254150idG c1254150idG = this.a.get(i);
        Intrinsics.checkExpressionValueIsNotNull(c1254150idG, "get(...)");
        return c1254150idG;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof C1254150idG) {
            return this.a.indexOf(obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof C1254150idG) {
            return this.a.lastIndexOf(obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final C1254150idG remove(int i) {
        C1254150idG c1254150idGRemove = this.a.remove(i);
        Intrinsics.checkExpressionValueIsNotNull(c1254150idGRemove, "removeAt(...)");
        return c1254150idGRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        if (obj instanceof C1254150idG) {
            return this.a.remove(obj);
        }
        return false;
    }

    public final C1254150idG LIZ(int i) {
        C1254150idG c1254150idG = this.a.get(i);
        if (c1254150idG.LJFF) {
            this.a.remove(i);
            Application application = C1254020id3.LIZ;
            List<C1254150idG> list = C1254020id3.LJII;
            synchronized (list) {
                ((ArrayList) list).add(c1254150idG);
            }
        }
        return c1254150idG;
    }

    @Override // java.util.List
    public final void add(int i, C1254150idG c1254150idG) {
        this.a.add(i, c1254150idG);
    }

    @Override // java.util.List
    public final C1254150idG set(int i, C1254150idG c1254150idG) {
        C1254150idG c1254150idG2 = this.a.set(i, c1254150idG);
        Intrinsics.checkExpressionValueIsNotNull(c1254150idG2, "set(...)");
        return c1254150idG2;
    }
}
