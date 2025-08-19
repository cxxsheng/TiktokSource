package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.LongIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes39.dex */
public final class LongSparseArrayKt {
    public static final Object DELETED = new Object();

    public static /* synthetic */ void getSize$annotations(RenamedLongSparseArray renamedLongSparseArray) {
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: androidx.collection.LongSparseArrayKt$valueIterator$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2426661<T> implements Iterator<T>, KMappedMarker {
        public final /* synthetic */ RenamedLongSparseArray<T> $this_valueIterator;
        public int index;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final int getIndex() {
            return this.index;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.index < this.$this_valueIterator.size()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            RenamedLongSparseArray<T> renamedLongSparseArray = this.$this_valueIterator;
            int i = this.index;
            this.index = i + 1;
            return renamedLongSparseArray.valueAt(i);
        }

        public final void setIndex(int i) {
            this.index = i;
        }

        public C2426661(RenamedLongSparseArray<T> renamedLongSparseArray) {
            this.$this_valueIterator = renamedLongSparseArray;
        }
    }

    public static final <E> boolean commonIsEmpty(RenamedLongSparseArray<E> renamedLongSparseArray) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        if (renamedLongSparseArray.size() == 0) {
            return true;
        }
        return false;
    }

    public static final <T> int getSize(RenamedLongSparseArray<T> renamedLongSparseArray) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        return renamedLongSparseArray.size();
    }

    public static final <T> boolean isNotEmpty(RenamedLongSparseArray<T> renamedLongSparseArray) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        return !renamedLongSparseArray.isEmpty();
    }

    public static final <T> LongIterator keyIterator(final RenamedLongSparseArray<T> renamedLongSparseArray) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        return new LongIterator() { // from class: androidx.collection.LongSparseArrayKt.keyIterator.1
            public int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.index < renamedLongSparseArray.size()) {
                    return true;
                }
                return false;
            }

            @Override // kotlin.collections.LongIterator
            public long nextLong() {
                RenamedLongSparseArray<T> renamedLongSparseArray2 = renamedLongSparseArray;
                int i = this.index;
                this.index = i + 1;
                return renamedLongSparseArray2.keyAt(i);
            }

            public final void setIndex(int i) {
                this.index = i;
            }
        };
    }

    public static final <T> Iterator<T> valueIterator(RenamedLongSparseArray<T> renamedLongSparseArray) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        return new C2426661(renamedLongSparseArray);
    }

    public static final <E> void commonClear(RenamedLongSparseArray<E> renamedLongSparseArray) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        int i = renamedLongSparseArray.size;
        Object[] objArr = renamedLongSparseArray.values;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        renamedLongSparseArray.size = 0;
        renamedLongSparseArray.garbage = false;
    }

    public static final <E> void commonGc(RenamedLongSparseArray<E> renamedLongSparseArray) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        int i = renamedLongSparseArray.size;
        long[] jArr = renamedLongSparseArray.keys;
        Object[] objArr = renamedLongSparseArray.values;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != DELETED) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        renamedLongSparseArray.garbage = false;
        renamedLongSparseArray.size = i2;
    }

    public static final <E> int commonSize(RenamedLongSparseArray<E> renamedLongSparseArray) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        if (renamedLongSparseArray.garbage) {
            int i = renamedLongSparseArray.size;
            long[] jArr = renamedLongSparseArray.keys;
            Object[] objArr = renamedLongSparseArray.values;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != DELETED) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            renamedLongSparseArray.garbage = false;
            renamedLongSparseArray.size = i2;
        }
        return renamedLongSparseArray.size;
    }

    public static final <E> String commonToString(RenamedLongSparseArray<E> renamedLongSparseArray) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        if (renamedLongSparseArray.size() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(renamedLongSparseArray.size * 28);
        sb.append('{');
        int i = renamedLongSparseArray.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(renamedLongSparseArray.keyAt(i2));
            sb.append('=');
            E eValueAt = renamedLongSparseArray.valueAt(i2);
            if (eValueAt != sb) {
                sb.append(eValueAt);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public static final <E> boolean commonContainsKey(RenamedLongSparseArray<E> renamedLongSparseArray, long j) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        if (renamedLongSparseArray.indexOfKey(j) >= 0) {
            return true;
        }
        return false;
    }

    public static final <E> boolean commonContainsValue(RenamedLongSparseArray<E> renamedLongSparseArray, E e) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        if (renamedLongSparseArray.indexOfValue(e) >= 0) {
            return true;
        }
        return false;
    }

    public static final <T> boolean contains(RenamedLongSparseArray<T> renamedLongSparseArray, long j) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        return renamedLongSparseArray.containsKey(j);
    }

    public static final <E> void commonPutAll(RenamedLongSparseArray<E> renamedLongSparseArray, RenamedLongSparseArray<? extends E> other) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        int size = other.size();
        for (int i = 0; i < size; i++) {
            renamedLongSparseArray.put(other.keyAt(i), other.valueAt(i));
        }
    }

    public static final <E> void commonRemoveAt(RenamedLongSparseArray<E> renamedLongSparseArray, int i) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        Object[] objArr = renamedLongSparseArray.values;
        Object obj = objArr[i];
        Object obj2 = DELETED;
        if (obj != obj2) {
            objArr[i] = obj2;
            renamedLongSparseArray.garbage = true;
        }
    }

    public static final <T> RenamedLongSparseArray<T> plus(RenamedLongSparseArray<T> renamedLongSparseArray, RenamedLongSparseArray<T> other) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        RenamedLongSparseArray<T> renamedLongSparseArray2 = new RenamedLongSparseArray<>(renamedLongSparseArray.size() + other.size());
        renamedLongSparseArray2.putAll(renamedLongSparseArray);
        renamedLongSparseArray2.putAll(other);
        return renamedLongSparseArray2;
    }

    public static final <E> E commonGet(RenamedLongSparseArray<E> renamedLongSparseArray, long j) {
        E e;
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(renamedLongSparseArray.keys, renamedLongSparseArray.size, j);
        if (iBinarySearch < 0 || (e = (E) renamedLongSparseArray.values[iBinarySearch]) == DELETED) {
            return null;
        }
        return e;
    }

    public static final <E> int commonIndexOfKey(RenamedLongSparseArray<E> renamedLongSparseArray, long j) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        if (renamedLongSparseArray.garbage) {
            int i = renamedLongSparseArray.size;
            long[] jArr = renamedLongSparseArray.keys;
            Object[] objArr = renamedLongSparseArray.values;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != DELETED) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            renamedLongSparseArray.garbage = false;
            renamedLongSparseArray.size = i2;
        }
        return ContainerHelpersKt.binarySearch(renamedLongSparseArray.keys, renamedLongSparseArray.size, j);
    }

    public static final <E> int commonIndexOfValue(RenamedLongSparseArray<E> renamedLongSparseArray, E e) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        if (renamedLongSparseArray.garbage) {
            int i = renamedLongSparseArray.size;
            long[] jArr = renamedLongSparseArray.keys;
            Object[] objArr = renamedLongSparseArray.values;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != DELETED) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            renamedLongSparseArray.garbage = false;
            renamedLongSparseArray.size = i2;
        }
        int i4 = renamedLongSparseArray.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (renamedLongSparseArray.values[i5] == e) {
                return i5;
            }
        }
        return -1;
    }

    public static final <E> void commonRemove(RenamedLongSparseArray<E> renamedLongSparseArray, long j) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(renamedLongSparseArray.keys, renamedLongSparseArray.size, j);
        if (iBinarySearch >= 0) {
            Object[] objArr = renamedLongSparseArray.values;
            Object obj = objArr[iBinarySearch];
            Object obj2 = DELETED;
            if (obj != obj2) {
                objArr[iBinarySearch] = obj2;
                renamedLongSparseArray.garbage = true;
            }
        }
    }

    public static final <T> void forEach(RenamedLongSparseArray<T> renamedLongSparseArray, Function2<? super Long, ? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int size = renamedLongSparseArray.size();
        for (int i = 0; i < size; i++) {
            action.invoke(Long.valueOf(renamedLongSparseArray.keyAt(i)), renamedLongSparseArray.valueAt(i));
        }
    }

    public static final <E> long commonKeyAt(RenamedLongSparseArray<E> renamedLongSparseArray, int i) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        if (i >= 0 && i < renamedLongSparseArray.size) {
            if (renamedLongSparseArray.garbage) {
                int i2 = renamedLongSparseArray.size;
                long[] jArr = renamedLongSparseArray.keys;
                Object[] objArr = renamedLongSparseArray.values;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj = objArr[i4];
                    if (obj != DELETED) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr[i3] = obj;
                            objArr[i4] = null;
                        }
                        i3++;
                    }
                }
                renamedLongSparseArray.garbage = false;
                renamedLongSparseArray.size = i3;
            }
            return renamedLongSparseArray.keys[i];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected index to be within 0..size()-1, but was ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static final <E> E commonValueAt(RenamedLongSparseArray<E> renamedLongSparseArray, int i) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        if (i >= 0 && i < renamedLongSparseArray.size) {
            if (renamedLongSparseArray.garbage) {
                int i2 = renamedLongSparseArray.size;
                long[] jArr = renamedLongSparseArray.keys;
                Object[] objArr = renamedLongSparseArray.values;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj = objArr[i4];
                    if (obj != DELETED) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr[i3] = obj;
                            objArr[i4] = null;
                        }
                        i3++;
                    }
                }
                renamedLongSparseArray.garbage = false;
                renamedLongSparseArray.size = i3;
            }
            return (E) renamedLongSparseArray.values[i];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected index to be within 0..size()-1, but was ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static final <E> E commonPutIfAbsent(RenamedLongSparseArray<E> renamedLongSparseArray, long j, E e) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        E e2 = renamedLongSparseArray.get(j);
        if (e2 == null) {
            renamedLongSparseArray.put(j, e);
        }
        return e2;
    }

    public static final <T> T getOrDefault(RenamedLongSparseArray<T> renamedLongSparseArray, long j, T t2) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        return renamedLongSparseArray.get(j, t2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with member function. Remove extension import!")
    public static final /* synthetic */ boolean remove(RenamedLongSparseArray renamedLongSparseArray, long j, Object obj) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        return renamedLongSparseArray.remove(j, obj);
    }

    public static final <T> void set(RenamedLongSparseArray<T> renamedLongSparseArray, long j, T t2) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        renamedLongSparseArray.put(j, t2);
    }

    public static final <E> E commonGet(RenamedLongSparseArray<E> renamedLongSparseArray, long j, E e) {
        E e2;
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(renamedLongSparseArray.keys, renamedLongSparseArray.size, j);
        if (iBinarySearch >= 0 && (e2 = (E) renamedLongSparseArray.values[iBinarySearch]) != DELETED) {
            return e2;
        }
        return e;
    }

    public static final <T extends E, E> T commonGetInternal(RenamedLongSparseArray<E> renamedLongSparseArray, long j, T t2) {
        T t3;
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(renamedLongSparseArray.keys, renamedLongSparseArray.size, j);
        if (iBinarySearch >= 0 && (t3 = (T) renamedLongSparseArray.values[iBinarySearch]) != DELETED) {
            return t3;
        }
        return t2;
    }

    public static final <E> boolean commonRemove(RenamedLongSparseArray<E> renamedLongSparseArray, long j, E e) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        int iIndexOfKey = renamedLongSparseArray.indexOfKey(j);
        if (iIndexOfKey >= 0 && Intrinsics.areEqual(e, renamedLongSparseArray.valueAt(iIndexOfKey))) {
            renamedLongSparseArray.removeAt(iIndexOfKey);
            return true;
        }
        return false;
    }

    public static final <E> E commonReplace(RenamedLongSparseArray<E> renamedLongSparseArray, long j, E e) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        int iIndexOfKey = renamedLongSparseArray.indexOfKey(j);
        if (iIndexOfKey >= 0) {
            Object[] objArr = renamedLongSparseArray.values;
            E e2 = (E) objArr[iIndexOfKey];
            objArr[iIndexOfKey] = e;
            return e2;
        }
        return null;
    }

    public static final <T> T getOrElse(RenamedLongSparseArray<T> renamedLongSparseArray, long j, Function0<? extends T> defaultValue) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        T t2 = renamedLongSparseArray.get(j);
        if (t2 == null) {
            return defaultValue.invoke();
        }
        return t2;
    }

    public static final <E> void commonAppend(RenamedLongSparseArray<E> renamedLongSparseArray, long j, E e) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        int i = renamedLongSparseArray.size;
        if (i != 0 && j <= renamedLongSparseArray.keys[i - 1]) {
            renamedLongSparseArray.put(j, e);
            return;
        }
        if (renamedLongSparseArray.garbage) {
            long[] jArr = renamedLongSparseArray.keys;
            if (i >= jArr.length) {
                Object[] objArr = renamedLongSparseArray.values;
                int i2 = 0;
                for (int i3 = 0; i3 < i; i3++) {
                    Object obj = objArr[i3];
                    if (obj != DELETED) {
                        if (i3 != i2) {
                            jArr[i2] = jArr[i3];
                            objArr[i2] = obj;
                            objArr[i3] = null;
                        }
                        i2++;
                    }
                }
                renamedLongSparseArray.garbage = false;
                renamedLongSparseArray.size = i2;
            }
        }
        int i4 = renamedLongSparseArray.size;
        if (i4 >= renamedLongSparseArray.keys.length) {
            int iIdealLongArraySize = ContainerHelpersKt.idealLongArraySize(i4 + 1);
            long[] jArrCopyOf = Arrays.copyOf(renamedLongSparseArray.keys, iIdealLongArraySize);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            renamedLongSparseArray.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(renamedLongSparseArray.values, iIdealLongArraySize);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            renamedLongSparseArray.values = objArrCopyOf;
        }
        renamedLongSparseArray.keys[i4] = j;
        renamedLongSparseArray.values[i4] = e;
        renamedLongSparseArray.size = i4 + 1;
    }

    public static final <E> void commonSetValueAt(RenamedLongSparseArray<E> renamedLongSparseArray, int i, E e) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        if (i >= 0 && i < renamedLongSparseArray.size) {
            if (renamedLongSparseArray.garbage) {
                int i2 = renamedLongSparseArray.size;
                long[] jArr = renamedLongSparseArray.keys;
                Object[] objArr = renamedLongSparseArray.values;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj = objArr[i4];
                    if (obj != DELETED) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr[i3] = obj;
                            objArr[i4] = null;
                        }
                        i3++;
                    }
                }
                renamedLongSparseArray.garbage = false;
                renamedLongSparseArray.size = i3;
            }
            renamedLongSparseArray.values[i] = e;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected index to be within 0..size()-1, but was ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static final <E> void commonPut(RenamedLongSparseArray<E> renamedLongSparseArray, long j, E e) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(renamedLongSparseArray.keys, renamedLongSparseArray.size, j);
        if (iBinarySearch >= 0) {
            renamedLongSparseArray.values[iBinarySearch] = e;
            return;
        }
        int i = ~iBinarySearch;
        int i2 = renamedLongSparseArray.size;
        if (i < i2) {
            Object[] objArr = renamedLongSparseArray.values;
            if (objArr[i] == DELETED) {
                renamedLongSparseArray.keys[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (renamedLongSparseArray.garbage) {
            long[] jArr = renamedLongSparseArray.keys;
            if (i2 >= jArr.length) {
                Object[] objArr2 = renamedLongSparseArray.values;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj = objArr2[i4];
                    if (obj != DELETED) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                renamedLongSparseArray.garbage = false;
                renamedLongSparseArray.size = i3;
                i = ~ContainerHelpersKt.binarySearch(renamedLongSparseArray.keys, i3, j);
            }
        }
        int i5 = renamedLongSparseArray.size;
        if (i5 >= renamedLongSparseArray.keys.length) {
            int iIdealLongArraySize = ContainerHelpersKt.idealLongArraySize(i5 + 1);
            long[] jArrCopyOf = Arrays.copyOf(renamedLongSparseArray.keys, iIdealLongArraySize);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            renamedLongSparseArray.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(renamedLongSparseArray.values, iIdealLongArraySize);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            renamedLongSparseArray.values = objArrCopyOf;
        }
        int i6 = renamedLongSparseArray.size;
        if (i6 - i != 0) {
            long[] jArr2 = renamedLongSparseArray.keys;
            int i7 = i + 1;
            ArraysKt.copyInto(jArr2, jArr2, i7, i, i6);
            Object[] objArr3 = renamedLongSparseArray.values;
            ArraysKt.copyInto(objArr3, objArr3, i7, i, renamedLongSparseArray.size);
        }
        renamedLongSparseArray.keys[i] = j;
        renamedLongSparseArray.values[i] = e;
        renamedLongSparseArray.size++;
    }

    public static final <E> boolean commonReplace(RenamedLongSparseArray<E> renamedLongSparseArray, long j, E e, E e2) {
        Intrinsics.checkNotNullParameter(renamedLongSparseArray, "<this>");
        int iIndexOfKey = renamedLongSparseArray.indexOfKey(j);
        if (iIndexOfKey >= 0 && Intrinsics.areEqual(renamedLongSparseArray.values[iIndexOfKey], e)) {
            renamedLongSparseArray.values[iIndexOfKey] = e2;
            return true;
        }
        return false;
    }
}
