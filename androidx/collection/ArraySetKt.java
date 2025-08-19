package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ArraySetKt {
    public static final <T> RenamedArraySet<T> arraySetOf() {
        return new RenamedArraySet<>(0);
    }

    public static final <E> int indexOfNull(RenamedArraySet<E> renamedArraySet) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        return indexOf(renamedArraySet, null, 0);
    }

    public static final <E> boolean isEmptyInternal(RenamedArraySet<E> renamedArraySet) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        if (renamedArraySet.get_size$collection() <= 0) {
            return true;
        }
        return false;
    }

    public static final <T> RenamedArraySet<T> arraySetOf(T... values) {
        Intrinsics.checkNotNullParameter(values, "values");
        RenamedArraySet<T> renamedArraySet = new RenamedArraySet<>(values.length);
        for (T t2 : values) {
            renamedArraySet.add(t2);
        }
        return renamedArraySet;
    }

    public static final <E> int hashCodeInternal(RenamedArraySet<E> renamedArraySet) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        int[] hashes$collection = renamedArraySet.getHashes$collection();
        int i = renamedArraySet.get_size$collection();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += hashes$collection[i3];
        }
        return i2;
    }

    public static final <E> void clearInternal(RenamedArraySet<E> renamedArraySet) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        if (renamedArraySet.get_size$collection() != 0) {
            renamedArraySet.setHashes$collection(ContainerHelpersKt.EMPTY_INTS);
            renamedArraySet.setArray$collection(ContainerHelpersKt.EMPTY_OBJECTS);
            renamedArraySet.set_size$collection(0);
        }
        if (renamedArraySet.get_size$collection() == 0) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> String toStringInternal(RenamedArraySet<E> renamedArraySet) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        if (renamedArraySet.isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(renamedArraySet.get_size$collection() * 14);
        sb.append('{');
        int i = renamedArraySet.get_size$collection();
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            E eValueAt = renamedArraySet.valueAt(i2);
            if (eValueAt != renamedArraySet) {
                sb.append(eValueAt);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public static final <E> void allocArrays(RenamedArraySet<E> renamedArraySet, int i) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        renamedArraySet.setHashes$collection(new int[i]);
        renamedArraySet.setArray$collection(new Object[i]);
    }

    public static final <E> boolean containsInternal(RenamedArraySet<E> renamedArraySet, E e) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        if (renamedArraySet.indexOf(e) >= 0) {
            return true;
        }
        return false;
    }

    public static final <E> E valueAtInternal(RenamedArraySet<E> renamedArraySet, int i) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        return (E) renamedArraySet.getArray$collection()[i];
    }

    public static final <E> int binarySearchInternal(RenamedArraySet<E> renamedArraySet, int i) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        try {
            return ContainerHelpersKt.binarySearch(renamedArraySet.getHashes$collection(), renamedArraySet.get_size$collection(), i);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> int indexOfInternal(RenamedArraySet<E> renamedArraySet, Object obj) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        if (obj == null) {
            return indexOfNull(renamedArraySet);
        }
        return indexOf(renamedArraySet, obj, obj.hashCode());
    }

    public static final <E> boolean removeAllInternal(RenamedArraySet<E> renamedArraySet, Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= renamedArraySet.remove(it.next());
        }
        return zRemove;
    }

    public static final <E> boolean removeInternal(RenamedArraySet<E> renamedArraySet, E e) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        int iIndexOf = renamedArraySet.indexOf(e);
        if (iIndexOf >= 0) {
            renamedArraySet.removeAt(iIndexOf);
            return true;
        }
        return false;
    }

    public static final <E> boolean addAllInternal(RenamedArraySet<E> renamedArraySet, Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        renamedArraySet.ensureCapacity(renamedArraySet.get_size$collection() + elements.size());
        Iterator<? extends E> it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= renamedArraySet.add(it.next());
        }
        return zAdd;
    }

    public static final <E> boolean containsAllInternal(RenamedArraySet<E> renamedArraySet, Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            if (!renamedArraySet.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static final <E> boolean equalsInternal(RenamedArraySet<E> renamedArraySet, Object obj) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        if (renamedArraySet == obj) {
            return true;
        }
        if (!(obj instanceof Set) || renamedArraySet.size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = renamedArraySet.get_size$collection();
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(renamedArraySet.valueAt(i2))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static final <E> boolean removeAllInternal(RenamedArraySet<E> renamedArraySet, RenamedArraySet<? extends E> array) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        Intrinsics.checkNotNullParameter(array, "array");
        int i = array.get_size$collection();
        int i2 = renamedArraySet.get_size$collection();
        for (int i3 = 0; i3 < i; i3++) {
            renamedArraySet.remove(array.valueAt(i3));
        }
        if (i2 == renamedArraySet.get_size$collection()) {
            return false;
        }
        return true;
    }

    public static final <E> boolean retainAllInternal(RenamedArraySet<E> renamedArraySet, Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z = false;
        for (int i = renamedArraySet.get_size$collection() - 1; -1 < i; i--) {
            if (!CollectionsKt___CollectionsKt.contains(elements, renamedArraySet.getArray$collection()[i])) {
                renamedArraySet.removeAt(i);
                z = true;
            }
        }
        return z;
    }

    public static final <E> void addAllInternal(RenamedArraySet<E> renamedArraySet, RenamedArraySet<? extends E> array) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        Intrinsics.checkNotNullParameter(array, "array");
        int i = array.get_size$collection();
        renamedArraySet.ensureCapacity(renamedArraySet.get_size$collection() + i);
        if (renamedArraySet.get_size$collection() == 0) {
            if (i > 0) {
                ArraysKt.copyInto$default(array.getHashes$collection(), renamedArraySet.getHashes$collection(), 0, 0, i, 6, (Object) null);
                ArraysKt.copyInto$default(array.getArray$collection(), renamedArraySet.getArray$collection(), 0, 0, i, 6, (Object) null);
                if (renamedArraySet.get_size$collection() == 0) {
                    renamedArraySet.set_size$collection(i);
                    return;
                }
                throw new ConcurrentModificationException();
            }
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            renamedArraySet.add(array.valueAt(i2));
        }
    }

    public static final <E> void ensureCapacityInternal(RenamedArraySet<E> renamedArraySet, int i) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        int i2 = renamedArraySet.get_size$collection();
        if (renamedArraySet.getHashes$collection().length < i) {
            int[] hashes$collection = renamedArraySet.getHashes$collection();
            Object[] array$collection = renamedArraySet.getArray$collection();
            allocArrays(renamedArraySet, i);
            if (renamedArraySet.get_size$collection() > 0) {
                ArraysKt.copyInto$default(hashes$collection, renamedArraySet.getHashes$collection(), 0, 0, renamedArraySet.get_size$collection(), 6, (Object) null);
                ArraysKt.copyInto$default(array$collection, renamedArraySet.getArray$collection(), 0, 0, renamedArraySet.get_size$collection(), 6, (Object) null);
            }
        }
        if (renamedArraySet.get_size$collection() == i2) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> boolean addInternal(RenamedArraySet<E> renamedArraySet, E e) {
        int iHashCode;
        int iIndexOf;
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        int i = renamedArraySet.get_size$collection();
        if (e == null) {
            iIndexOf = indexOfNull(renamedArraySet);
            iHashCode = 0;
        } else {
            iHashCode = e.hashCode();
            iIndexOf = indexOf(renamedArraySet, e, iHashCode);
        }
        if (iIndexOf >= 0) {
            return false;
        }
        int i2 = ~iIndexOf;
        if (i >= renamedArraySet.getHashes$collection().length) {
            int i3 = 8;
            if (i >= 8) {
                i3 = (i >> 1) + i;
            } else if (i < 4) {
                i3 = 4;
            }
            int[] hashes$collection = renamedArraySet.getHashes$collection();
            Object[] array$collection = renamedArraySet.getArray$collection();
            allocArrays(renamedArraySet, i3);
            if (i == renamedArraySet.get_size$collection()) {
                if (renamedArraySet.getHashes$collection().length != 0) {
                    ArraysKt.copyInto$default(hashes$collection, renamedArraySet.getHashes$collection(), 0, 0, hashes$collection.length, 6, (Object) null);
                    ArraysKt.copyInto$default(array$collection, renamedArraySet.getArray$collection(), 0, 0, array$collection.length, 6, (Object) null);
                }
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i2 < i) {
            int i4 = i2 + 1;
            ArraysKt.copyInto(renamedArraySet.getHashes$collection(), renamedArraySet.getHashes$collection(), i4, i2, i);
            ArraysKt.copyInto(renamedArraySet.getArray$collection(), renamedArraySet.getArray$collection(), i4, i2, i);
        }
        if (i == renamedArraySet.get_size$collection() && i2 < renamedArraySet.getHashes$collection().length) {
            renamedArraySet.getHashes$collection()[i2] = iHashCode;
            renamedArraySet.getArray$collection()[i2] = e;
            renamedArraySet.set_size$collection(renamedArraySet.get_size$collection() + 1);
            return true;
        }
        throw new ConcurrentModificationException();
    }

    public static final <E> E removeAtInternal(RenamedArraySet<E> renamedArraySet, int i) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        int i2 = renamedArraySet.get_size$collection();
        E e = (E) renamedArraySet.getArray$collection()[i];
        if (i2 <= 1) {
            renamedArraySet.clear();
            return e;
        }
        int i3 = i2 - 1;
        int i4 = 8;
        if (renamedArraySet.getHashes$collection().length > 8 && renamedArraySet.get_size$collection() < renamedArraySet.getHashes$collection().length / 3) {
            if (renamedArraySet.get_size$collection() > 8) {
                i4 = renamedArraySet.get_size$collection() + (renamedArraySet.get_size$collection() >> 1);
            }
            int[] hashes$collection = renamedArraySet.getHashes$collection();
            Object[] array$collection = renamedArraySet.getArray$collection();
            allocArrays(renamedArraySet, i4);
            if (i > 0) {
                ArraysKt.copyInto$default(hashes$collection, renamedArraySet.getHashes$collection(), 0, 0, i, 6, (Object) null);
                ArraysKt.copyInto$default(array$collection, renamedArraySet.getArray$collection(), 0, 0, i, 6, (Object) null);
            }
            if (i < i3) {
                int i5 = i + 1;
                int i6 = i3 + 1;
                ArraysKt.copyInto(hashes$collection, renamedArraySet.getHashes$collection(), i, i5, i6);
                ArraysKt.copyInto(array$collection, renamedArraySet.getArray$collection(), i, i5, i6);
            }
        } else {
            if (i < i3) {
                int i7 = i + 1;
                int i8 = i3 + 1;
                ArraysKt.copyInto(renamedArraySet.getHashes$collection(), renamedArraySet.getHashes$collection(), i, i7, i8);
                ArraysKt.copyInto(renamedArraySet.getArray$collection(), renamedArraySet.getArray$collection(), i, i7, i8);
            }
            renamedArraySet.getArray$collection()[i3] = null;
        }
        if (i2 == renamedArraySet.get_size$collection()) {
            renamedArraySet.set_size$collection(i3);
            return e;
        }
        throw new ConcurrentModificationException();
    }

    public static final <E> int indexOf(RenamedArraySet<E> renamedArraySet, Object obj, int i) {
        Intrinsics.checkNotNullParameter(renamedArraySet, "<this>");
        int i2 = renamedArraySet.get_size$collection();
        if (i2 == 0) {
            return -1;
        }
        int iBinarySearchInternal = binarySearchInternal(renamedArraySet, i);
        if (iBinarySearchInternal < 0 || Intrinsics.areEqual(obj, renamedArraySet.getArray$collection()[iBinarySearchInternal])) {
            return iBinarySearchInternal;
        }
        int i3 = iBinarySearchInternal + 1;
        while (i3 < i2 && renamedArraySet.getHashes$collection()[i3] == i) {
            if (Intrinsics.areEqual(obj, renamedArraySet.getArray$collection()[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iBinarySearchInternal - 1; i4 >= 0 && renamedArraySet.getHashes$collection()[i4] == i; i4--) {
            if (Intrinsics.areEqual(obj, renamedArraySet.getArray$collection()[i4])) {
                return i4;
            }
        }
        return ~i3;
    }
}
