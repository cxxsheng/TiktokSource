package X;

import com.bytedance.android.gamecp.common.collection.ObservableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;

/* renamed from: X.0jFA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277650jFA<E> extends ObservableList<E> implements KMutableList {
    public final List<E> c;

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList
    public final int LIZ() {
        return this.c.size();
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List
    public final void add(int i, E e) {
        this.c.add(i, e);
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List
    public final boolean addAll(int i, Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.c.addAll(i, elements);
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.c.addAll(elements);
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List, java.util.Collection
    public final void clear() {
        this.c.clear();
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.c.contains(obj);
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.c.containsAll(elements);
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List
    public final E get(int i) {
        return this.c.get(i);
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List
    public final int indexOf(Object obj) {
        return this.c.indexOf(obj);
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return this.c.iterator();
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List
    public final int lastIndexOf(Object obj) {
        return this.c.lastIndexOf(obj);
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List
    public final ListIterator<E> listIterator() {
        return this.c.listIterator();
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List
    public final ListIterator<E> listIterator(int i) {
        return this.c.listIterator(i);
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.c.removeAll(elements);
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.c.retainAll(elements);
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List
    public final E set(int i, E e) {
        return this.c.set(i, e);
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List
    public final List<E> subList(int i, int i2) {
        return this.c.subList(i, i2);
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List
    public final E remove(int i) {
        return this.c.remove(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1277650jFA(List<E> list) {
        super(list);
        Intrinsics.checkNotNullParameter(list, "list");
        this.c = list;
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List, java.util.Collection
    public final boolean add(E e) {
        boolean zAdd = this.c.add(e);
        ObservableList.DataChangeType type = ObservableList.DataChangeType.ADD;
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<Function2<ObservableList.DataChangeType, E, Unit>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().invoke(type, e);
        }
        return zAdd;
    }

    @Override // com.bytedance.android.gamecp.common.collection.ObservableList, java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        boolean zRemove = this.c.remove(obj);
        ObservableList.DataChangeType type = ObservableList.DataChangeType.REMOVE;
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<Function2<ObservableList.DataChangeType, E, Unit>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().invoke(type, obj);
        }
        return zRemove;
    }
}
