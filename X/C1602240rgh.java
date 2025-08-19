package X;

import com.bytedance.live.zdanmaku.data.Danmaku;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;

/* renamed from: X.0rgh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602240rgh<T extends Danmaku> implements List<T>, KMutableList {
    public final InterfaceC1602200rgd<T> a;
    public final List<T> b;

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> collection) {
        return this.b.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.Collection
    public final Stream<T> parallelStream() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.b.size();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Spliterator<T> spliterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final Stream<T> stream() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return new C1602230rgg(this.b.listIterator(), this.a);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return new C1602230rgg(this.b.listIterator(), this.a);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        List<T> list = this.b;
        for (T t2 : list) {
            t2.LJFF(Danmaku.State.HIDDEN);
            this.a.LIZIZ(t2);
        }
        list.clear();
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate<? super T> predicate) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator<T> unaryOperator) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Danmaku) {
            return this.b.contains(obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        T t2 = this.b.get(i);
        Intrinsics.checkExpressionValueIsNotNull(t2, "get(...)");
        return t2;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Danmaku) {
            return this.b.indexOf(obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Danmaku) {
            return this.b.lastIndexOf(obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i) {
        return new C1602230rgg(this.b.listIterator(i), this.a);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        T tRemove = this.b.remove(i);
        tRemove.LJFF(Danmaku.State.HIDDEN);
        this.a.LIZIZ(tRemove);
        return tRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        Danmaku danmaku = (Danmaku) obj;
        boolean zAdd = this.b.add(danmaku);
        danmaku.LJFF(Danmaku.State.VISIBLE);
        this.a.LIZ(danmaku);
        return zAdd;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        boolean zAddAll = this.b.addAll(collection);
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            Danmaku danmaku = (Danmaku) it.next();
            danmaku.LJFF(Danmaku.State.VISIBLE);
            this.a.LIZ(danmaku);
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        if (obj instanceof Danmaku) {
            Danmaku danmaku = (Danmaku) obj;
            boolean zRemove = this.b.remove(danmaku);
            danmaku.LJFF(Danmaku.State.HIDDEN);
            this.a.LIZIZ(danmaku);
            return zRemove;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        boolean zRemoveAll = this.b.removeAll(collection);
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            Danmaku danmaku = (Danmaku) it.next();
            danmaku.LJFF(Danmaku.State.HIDDEN);
            this.a.LIZIZ(danmaku);
        }
        return zRemoveAll;
    }

    public C1602240rgh(C1601940rgD c1601940rgD, List list) {
        this.a = c1601940rgD;
        this.b = list;
    }

    @Override // java.util.List
    public final List<T> subList(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        Danmaku danmaku = (Danmaku) obj;
        this.b.add(i, danmaku);
        danmaku.LJFF(Danmaku.State.VISIBLE);
        this.a.LIZ(danmaku);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        Danmaku danmaku = (Danmaku) obj;
        List<T> list = this.b;
        danmaku.LJFF(Danmaku.State.VISIBLE);
        this.a.LIZIZ(danmaku);
        Danmaku danmaku2 = (Danmaku) list.set(i, danmaku);
        danmaku2.LJFF(Danmaku.State.HIDDEN);
        this.a.LIZIZ(danmaku2);
        return danmaku2;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends T> collection) {
        boolean zAddAll = this.b.addAll(i, collection);
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            Danmaku danmaku = (Danmaku) it.next();
            danmaku.LJFF(Danmaku.State.VISIBLE);
            this.a.LIZ(danmaku);
        }
        return zAddAll;
    }
}
