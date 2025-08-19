package X;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0FJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392290FJo implements List<C0FK7>, KMappedMarker {
    public final int a;
    public final int b;
    public final /* synthetic */ C392280FJn c;

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, C0FK7 c0fk7) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends C0FK7> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends C0FK7> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ C0FK7 remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator<C0FK7> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ C0FK7 set(int i, C0FK7 c0fk7) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void sort(Comparator<? super C0FK7> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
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
        return this.b - this.a;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        if (this.b - this.a == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<C0FK7> iterator() {
        C392280FJn c392280FJn = this.c;
        int i = this.a;
        return new C392300FJp(c392280FJn, i, i, this.b);
    }

    @Override // java.util.List
    public final ListIterator<C0FK7> listIterator() {
        C392280FJn c392280FJn = this.c;
        int i = this.a;
        return new C392300FJp(c392280FJn, i, i, this.b);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof C0FK7) || indexOf(obj) == -1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List
    public final C0FK7 get(int i) {
        C373040Ed9 c373040Ed9 = this.c.a[i + this.a];
        Intrinsics.checkNotNull(c373040Ed9, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return c373040Ed9;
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
    public final ListIterator<C0FK7> listIterator(int i) {
        C392280FJn c392280FJn = this.c;
        int i2 = this.a;
        return new C392300FJp(c392280FJn, i + i2, i2, this.b);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i;
        int i2;
        if (!(obj instanceof C0FK7) || (i = this.a) > (i2 = this.b)) {
            return -1;
        }
        while (!Intrinsics.areEqual(this.c.a[i], obj)) {
            if (i == i2) {
                return -1;
            }
            i++;
        }
        return i - this.a;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i;
        int i2;
        if (!(obj instanceof C0FK7) || (i2 = this.a) > (i = this.b)) {
            return -1;
        }
        while (!Intrinsics.areEqual(this.c.a[i], obj)) {
            if (i == i2) {
                return -1;
            }
            i--;
        }
        return i - this.a;
    }

    @Override // java.util.List
    public final List<C0FK7> subList(int i, int i2) {
        C392280FJn c392280FJn = this.c;
        int i3 = this.a;
        return new C392290FJo(c392280FJn, i + i3, i3 + i2);
    }

    public C392290FJo(C392280FJn c392280FJn, int i, int i2) {
        this.c = c392280FJn;
        this.a = i;
        this.b = i2;
    }
}
