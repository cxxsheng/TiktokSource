package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;

/* renamed from: X.181o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212597181o<V> implements List<V>, KMutableList {
    public final /* synthetic */ List<V> a;

    @Override // java.util.List
    public final void add(int i, V v) {
        this.a.add(i, v);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(V v) {
        return this.a.add(v);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends V> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.addAll(i, elements);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends V> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.addAll(elements);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.a.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.containsAll(elements);
    }

    @Override // java.util.List
    public final V get(int i) {
        return this.a.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.a.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        return this.a.iterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return this.a.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator<V> listIterator() {
        return this.a.listIterator();
    }

    @Override // java.util.List
    public final ListIterator<V> listIterator(int i) {
        return this.a.listIterator(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.a.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.removeAll(elements);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.retainAll(elements);
    }

    @Override // java.util.List
    public final V set(int i, V v) {
        return this.a.set(i, v);
    }

    @Override // java.util.List
    public final List<V> subList(int i, int i2) {
        return this.a.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) CollectionToArray.toArray(this, array);
    }

    public C212597181o() {
        this(false);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.List
    public final V remove(int i) {
        return this.a.remove(i);
    }

    public C212597181o(boolean z) {
        List<V> arrayList;
        if (z) {
            arrayList = Collections.synchronizedList(new ArrayList());
            Intrinsics.checkNotNullExpressionValue(arrayList, "synchronizedList(mutableListOf())");
        } else {
            arrayList = new ArrayList<>();
        }
        this.a = arrayList;
    }
}
