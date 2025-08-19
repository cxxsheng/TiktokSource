package X;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0FJn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392280FJn implements List<C0FK7>, KMappedMarker {
    public Object[] a = new Object[16];
    public long[] b = new long[16];
    public int c = -1;
    public int d;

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
        return this.d;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.c = -1;
        LJ();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        if (this.d == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<C0FK7> iterator() {
        return new C392300FJp(this, 0, 7);
    }

    @Override // java.util.List
    public final ListIterator<C0FK7> listIterator() {
        return new C392300FJp(this, 0, 7);
    }

    public final void LJ() {
        int i = this.c + 1;
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(this);
        if (i <= lastIndex) {
            while (true) {
                this.a[i] = null;
                if (i == lastIndex) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.d = this.c + 1;
    }

    public final long LIZ() {
        long jLIZ = C392310FJq.LIZ(Float.POSITIVE_INFINITY, false);
        int i = this.c + 1;
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(this);
        if (i <= lastIndex) {
            while (true) {
                long j = this.b[i];
                if (C392270FJm.LIZ(j, jLIZ) < 0) {
                    jLIZ = j;
                }
                if (Float.intBitsToFloat((int) (jLIZ >> 32)) < 0.0f && C392270FJm.LIZIZ(jLIZ)) {
                    return jLIZ;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return jLIZ;
    }

    @Override // java.util.List
    public final ListIterator<C0FK7> listIterator(int i) {
        return new C392300FJp(this, i, 6);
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
        C373040Ed9 c373040Ed9 = this.a[i];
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
    public final int indexOf(Object obj) {
        int lastIndex;
        if ((obj instanceof C0FK7) && (lastIndex = CollectionsKt__CollectionsKt.getLastIndex(this)) >= 0) {
            int i = 0;
            while (!Intrinsics.areEqual(this.a[i], obj)) {
                if (i != lastIndex) {
                    i++;
                }
            }
            return i;
        }
        return -1;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof C0FK7)) {
            return -1;
        }
        for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(this); -1 < lastIndex; lastIndex--) {
            if (Intrinsics.areEqual(this.a[lastIndex], obj)) {
                return lastIndex;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final List<C0FK7> subList(int i, int i2) {
        return new C392290FJo(this, i, i2);
    }

    public final void LIZLLL(C0FK7 c0fk7, float f, boolean z, Function0<Unit> function0) {
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        Object[] objArr = this.a;
        if (i2 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.a = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.b, length);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.b = jArrCopyOf;
        }
        Object[] objArr2 = this.a;
        int i3 = this.c;
        objArr2[i3] = c0fk7;
        this.b[i3] = C392310FJq.LIZ(f, z);
        LJ();
        function0.invoke();
        this.c = i;
    }
}
