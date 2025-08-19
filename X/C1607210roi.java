package X;

import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.util.UtilsKt;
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

/* renamed from: X.0roi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607210roi implements List<AbsBarrage>, KMutableList {
    public final InterfaceC1607230rok a;
    public final List<AbsBarrage> b;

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
    public final Stream<AbsBarrage> parallelStream() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.b.size();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Spliterator<AbsBarrage> spliterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final Stream<AbsBarrage> stream() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<AbsBarrage> iterator() {
        return new C1607220roj(this.b.listIterator(), this.a);
    }

    @Override // java.util.List
    public final ListIterator<AbsBarrage> listIterator() {
        return new C1607220roj(this.b.listIterator(), this.a);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        List<AbsBarrage> list = this.b;
        for (AbsBarrage absBarrage : list) {
            absBarrage.LJIILL(AbsBarrage.State.HIDDEN);
            this.a.LIZIZ(absBarrage);
        }
        list.clear();
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate<? super AbsBarrage> predicate) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator<AbsBarrage> unaryOperator) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof AbsBarrage) {
            return this.b.contains(obj);
        }
        return false;
    }

    @Override // java.util.List
    public final AbsBarrage get(int i) {
        AbsBarrage absBarrage = this.b.get(i);
        Intrinsics.checkExpressionValueIsNotNull(absBarrage, "get(...)");
        return absBarrage;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof AbsBarrage) {
            return this.b.indexOf(obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof AbsBarrage) {
            return this.b.lastIndexOf(obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator<AbsBarrage> listIterator(int i) {
        return new C1607220roj(this.b.listIterator(i), this.a);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        if (obj instanceof AbsBarrage) {
            AbsBarrage absBarrage = (AbsBarrage) obj;
            UtilsKt.LIZ();
            boolean zRemove = this.b.remove(absBarrage);
            absBarrage.LJIILL(AbsBarrage.State.HIDDEN);
            this.a.LIZIZ(absBarrage);
            return zRemove;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        AbsBarrage absBarrage = (AbsBarrage) obj;
        UtilsKt.LIZ();
        boolean zAdd = this.b.add(absBarrage);
        absBarrage.LJIILL(AbsBarrage.State.VISIBLE);
        this.a.LIZ();
        return zAdd;
    }

    @Override // java.util.List
    public final AbsBarrage remove(int i) {
        UtilsKt.LIZ();
        AbsBarrage absBarrageRemove = this.b.remove(i);
        absBarrageRemove.LJIILL(AbsBarrage.State.HIDDEN);
        this.a.LIZIZ(absBarrageRemove);
        return absBarrageRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        UtilsKt.LIZ();
        boolean zRemoveAll = this.b.removeAll(collection);
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            AbsBarrage absBarrage = (AbsBarrage) it.next();
            absBarrage.LJIILL(AbsBarrage.State.HIDDEN);
            this.a.LIZIZ(absBarrage);
        }
        return zRemoveAll;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends AbsBarrage> collection) {
        UtilsKt.LIZ();
        boolean zAddAll = this.b.addAll(collection);
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            ((AbsBarrage) it.next()).LJIILL(AbsBarrage.State.VISIBLE);
            this.a.LIZ();
        }
        return zAddAll;
    }

    public C1607210roi(C1906507Sa c1906507Sa, List list) {
        this.a = c1906507Sa;
        this.b = list;
    }

    @Override // java.util.List
    public final List<AbsBarrage> subList(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final void add(int i, AbsBarrage absBarrage) {
        AbsBarrage absBarrage2 = absBarrage;
        UtilsKt.LIZ();
        this.b.add(i, absBarrage2);
        absBarrage2.LJIILL(AbsBarrage.State.VISIBLE);
        this.a.LIZ();
    }

    @Override // java.util.List
    public final AbsBarrage set(int i, AbsBarrage absBarrage) {
        AbsBarrage absBarrage2 = absBarrage;
        List<AbsBarrage> list = this.b;
        absBarrage2.LJIILL(AbsBarrage.State.VISIBLE);
        this.a.LIZIZ(absBarrage2);
        AbsBarrage absBarrage3 = list.set(i, absBarrage2);
        absBarrage3.LJIILL(AbsBarrage.State.HIDDEN);
        this.a.LIZIZ(absBarrage3);
        return absBarrage3;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends AbsBarrage> collection) {
        UtilsKt.LIZ();
        boolean zAddAll = this.b.addAll(i, collection);
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            ((AbsBarrage) it.next()).LJIILL(AbsBarrage.State.VISIBLE);
            this.a.LIZ();
        }
        return zAddAll;
    }
}
