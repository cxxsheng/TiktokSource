package X;

import X.C21120317eA;
import com.bytedance.android.anya.MVIState;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;

/* renamed from: X.17eB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21120417eB<T extends MVIState<?>> implements List<T>, KMutableList {
    public final List<T> a;
    public final int b;
    public final /* synthetic */ C21120317eA c;

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> collection) {
        return this.a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        return this.a.retainAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return new C21120317eA.a(this.a.iterator(), this.b);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.c.LJI(new C21120117e8(this.b, this.a.size()));
        this.a.clear();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof MVIState) {
            return this.a.contains(obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        T t2 = this.a.get(i);
        Intrinsics.checkExpressionValueIsNotNull(t2, "get(...)");
        return t2;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof MVIState) {
            return this.a.indexOf(obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof MVIState) {
            return this.a.lastIndexOf(obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i) {
        return new C21120517eC(this.c, this.a.listIterator(i), this.b);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf;
        if ((obj instanceof MVIState) && (iIndexOf = indexOf(obj)) >= 0) {
            this.c.LJI(new C21120117e8(this.b + iIndexOf));
            this.a.remove(iIndexOf);
            return true;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        MVIState mVIState = (MVIState) obj;
        mVIState.notifyParentNodeChange = this.c.LIZLLL();
        this.c.LJI(new C21120217e9(this.a.size() + this.b));
        return this.a.add(mVIState);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            ((MVIState) it.next()).notifyParentNodeChange = this.c.LIZLLL();
        }
        this.c.LJI(new C21120217e9(this.a.size() + this.b, collection.size()));
        return this.a.addAll(collection);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        this.c.LJI(new C21120117e8(this.b + i));
        return this.a.remove(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        Iterator it = CollectionsKt___CollectionsKt.toSet(collection).iterator();
        while (it.hasNext()) {
            int iIndexOf = this.a.indexOf(it.next());
            if (iIndexOf >= 0) {
                this.c.LJI(new C21120117e8(iIndexOf + this.b));
            }
        }
        return this.a.removeAll(collection);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        MVIState mVIState = (MVIState) obj;
        mVIState.notifyParentNodeChange = this.c.LIZLLL();
        this.c.LJI(new C21120217e9(this.b + i));
        this.a.add(i, mVIState);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        MVIState mVIState = (MVIState) obj;
        mVIState.notifyParentNodeChange = this.c.LIZLLL();
        this.c.LJI(new C21119617e3(this.b + i));
        return this.a.set(i, mVIState);
    }

    @Override // java.util.List
    public final List<T> subList(int i, int i2) {
        return new C21120417eB(this.c, this.a.subList(i, i2), this.b + i);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends T> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            ((MVIState) it.next()).notifyParentNodeChange = this.c.LIZLLL();
        }
        this.c.LJI(new C21120217e9(this.b + i, collection.size()));
        return this.a.addAll(i, collection);
    }

    public C21120417eB(C21120317eA c21120317eA, List<T> list, int i) {
        this.c = c21120317eA;
        this.a = list;
        this.b = i;
    }
}
