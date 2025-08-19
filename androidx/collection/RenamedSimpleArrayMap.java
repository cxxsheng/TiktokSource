package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class RenamedSimpleArrayMap<K, V> {
    public Object[] array;
    public int[] hashes;
    public int size;

    public int size() {
        return this.size;
    }

    public RenamedSimpleArrayMap() {
        this(0);
    }

    public boolean isEmpty() {
        if (this.size <= 0) {
            return true;
        }
        return false;
    }

    public void clear() {
        if (this.size > 0) {
            this.hashes = ContainerHelpersKt.EMPTY_INTS;
            this.array = ContainerHelpersKt.EMPTY_OBJECTS;
            this.size = 0;
        }
        if (this.size <= 0) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public int hashCode() {
        int iHashCode;
        int[] iArr = this.hashes;
        Object[] objArr = this.array;
        int i = this.size;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            int i5 = iArr[i3];
            if (obj != null) {
                iHashCode = obj.hashCode();
            } else {
                iHashCode = 0;
            }
            i4 += iHashCode ^ i5;
            i3++;
            i2 += 2;
        }
        return i4;
    }

    private final int indexOfNull() {
        int i = this.size;
        if (i == 0) {
            return -1;
        }
        int iBinarySearch = ContainerHelpersKt.binarySearch(this.hashes, i, 0);
        if (iBinarySearch < 0 || this.array[iBinarySearch << 1] == null) {
            return iBinarySearch;
        }
        int i2 = iBinarySearch + 1;
        while (i2 < i && this.hashes[i2] == 0) {
            if (this.array[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iBinarySearch - 1; i3 >= 0 && this.hashes[i3] == 0; i3--) {
            if (this.array[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.size * 28);
        sb.append('{');
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            K kKeyAt = keyAt(i2);
            if (kKeyAt != sb) {
                sb.append(kKeyAt);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vValueAt = valueAt(i2);
            if (vValueAt != sb) {
                sb.append(vValueAt);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public RenamedSimpleArrayMap(RenamedSimpleArrayMap<? extends K, ? extends V> renamedSimpleArrayMap) {
        this(0);
        if (renamedSimpleArrayMap != null) {
            putAll(renamedSimpleArrayMap);
        }
    }

    public boolean containsKey(K k) {
        if (indexOfKey(k) >= 0) {
            return true;
        }
        return false;
    }

    public boolean containsValue(V v) {
        if (__restricted$indexOfValue(v) >= 0) {
            return true;
        }
        return false;
    }

    public int indexOfKey(K k) {
        if (k == null) {
            return indexOfNull();
        }
        return indexOf(k, k.hashCode());
    }

    public V remove(K k) {
        int iIndexOfKey = indexOfKey(k);
        if (iIndexOfKey >= 0) {
            return removeAt(iIndexOfKey);
        }
        return null;
    }

    public RenamedSimpleArrayMap(int i) {
        int[] iArr;
        Object[] objArr;
        if (i == 0) {
            iArr = ContainerHelpersKt.EMPTY_INTS;
        } else {
            iArr = new int[i];
        }
        this.hashes = iArr;
        if (i == 0) {
            objArr = ContainerHelpersKt.EMPTY_OBJECTS;
        } else {
            objArr = new Object[i << 1];
        }
        this.array = objArr;
    }

    public V get(K k) {
        int iIndexOfKey = indexOfKey(k);
        if (iIndexOfKey >= 0) {
            return (V) this.array[(iIndexOfKey << 1) + 1];
        }
        return null;
    }

    public final int __restricted$indexOfValue(V v) {
        int i = this.size * 2;
        Object[] objArr = this.array;
        if (v == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (Intrinsics.areEqual(v, objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public void ensureCapacity(int i) {
        int i2 = this.size;
        int[] iArr = this.hashes;
        if (iArr.length < i) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.array = objArrCopyOf;
        }
        if (this.size == i2) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public K keyAt(int i) {
        if (i >= 0 && i < this.size) {
            return (K) this.array[i << 1];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected index to be within 0..size()-1, but was ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public void putAll(RenamedSimpleArrayMap<? extends K, ? extends V> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        int i = map.size;
        ensureCapacity(this.size + i);
        if (this.size == 0) {
            if (i > 0) {
                ArraysKt.copyInto(map.hashes, this.hashes, 0, 0, i);
                ArraysKt.copyInto(map.array, this.array, 0, 0, i << 1);
                this.size = i;
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            put(map.keyAt(i2), map.valueAt(i2));
        }
    }

    public V valueAt(int i) {
        if (i >= 0 && i < this.size) {
            return (V) this.array[(i << 1) + 1];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected index to be within 0..size()-1, but was ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof RenamedSimpleArrayMap) {
                if (size() != ((RenamedSimpleArrayMap) obj).size()) {
                    return false;
                }
                RenamedSimpleArrayMap renamedSimpleArrayMap = (RenamedSimpleArrayMap) obj;
                int i = this.size;
                for (int i2 = 0; i2 < i; i2++) {
                    K kKeyAt = keyAt(i2);
                    V vValueAt = valueAt(i2);
                    Object obj2 = renamedSimpleArrayMap.get(kKeyAt);
                    if (vValueAt == null) {
                        if (obj2 == null && renamedSimpleArrayMap.containsKey(kKeyAt)) {
                        }
                        return false;
                    }
                    if (!Intrinsics.areEqual(vValueAt, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.size;
            for (int i4 = 0; i4 < i3; i4++) {
                K kKeyAt2 = keyAt(i4);
                V vValueAt2 = valueAt(i4);
                Object obj3 = ((Map) obj).get(kKeyAt2);
                if (vValueAt2 == null) {
                    if (obj3 == null && ((Map) obj).containsKey(kKeyAt2)) {
                    }
                    return false;
                }
                if (!Intrinsics.areEqual(vValueAt2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public V removeAt(int i) {
        if (i >= 0 && i < this.size) {
            Object[] objArr = this.array;
            int i2 = i << 1;
            V v = (V) objArr[i2 + 1];
            int i3 = this.size;
            if (i3 <= 1) {
                clear();
                return v;
            }
            int i4 = i3 - 1;
            int[] iArr = this.hashes;
            int i5 = 8;
            if (iArr.length > 8 && i3 < iArr.length / 3) {
                if (i3 > 8) {
                    i5 = i3 + (i3 >> 1);
                }
                int[] iArrCopyOf = Arrays.copyOf(iArr, i5);
                Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
                this.hashes = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(this.array, i5 << 1);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                this.array = objArrCopyOf;
                if (i3 == this.size) {
                    if (i > 0) {
                        ArraysKt.copyInto(iArr, this.hashes, 0, 0, i);
                        ArraysKt.copyInto(objArr, this.array, 0, 0, i2);
                    }
                    if (i < i4) {
                        int i6 = i + 1;
                        int i7 = i4 + 1;
                        ArraysKt.copyInto(iArr, this.hashes, i, i6, i7);
                        ArraysKt.copyInto(objArr, this.array, i2, i6 << 1, i7 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (i < i4) {
                    int i8 = i + 1;
                    int i9 = i4 + 1;
                    ArraysKt.copyInto(iArr, iArr, i, i8, i9);
                    Object[] objArr2 = this.array;
                    ArraysKt.copyInto(objArr2, objArr2, i2, i8 << 1, i9 << 1);
                }
                Object[] objArr3 = this.array;
                int i10 = i4 << 1;
                objArr3[i10] = null;
                objArr3[i10 + 1] = null;
            }
            if (i3 == this.size) {
                this.size = i4;
                return v;
            }
            throw new ConcurrentModificationException();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected index to be within 0..size()-1, but was ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T extends V> T getOrDefaultInternal(Object obj, T t2) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey >= 0) {
            return (T) this.array[(iIndexOfKey << 1) + 1];
        }
        return t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V getOrDefault(Object obj, V v) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey >= 0) {
            return (V) this.array[(iIndexOfKey << 1) + 1];
        }
        return v;
    }

    public V putIfAbsent(K k, V v) {
        V v2 = get(k);
        if (v2 == null) {
            return put(k, v);
        }
        return v2;
    }

    public V replace(K k, V v) {
        int iIndexOfKey = indexOfKey(k);
        if (iIndexOfKey >= 0) {
            return setValueAt(iIndexOfKey, v);
        }
        return null;
    }

    public boolean remove(K k, V v) {
        int iIndexOfKey = indexOfKey(k);
        if (iIndexOfKey >= 0 && Intrinsics.areEqual(v, valueAt(iIndexOfKey))) {
            removeAt(iIndexOfKey);
            return true;
        }
        return false;
    }

    public V setValueAt(int i, V v) {
        if (i >= 0 && i < this.size) {
            int i2 = (i << 1) + 1;
            Object[] objArr = this.array;
            V v2 = (V) objArr[i2];
            objArr[i2] = v;
            return v2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected index to be within 0..size()-1, but was ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    private final int indexOf(K k, int i) {
        int i2 = this.size;
        if (i2 == 0) {
            return -1;
        }
        int iBinarySearch = ContainerHelpersKt.binarySearch(this.hashes, i2, i);
        if (iBinarySearch < 0 || Intrinsics.areEqual(k, this.array[iBinarySearch << 1])) {
            return iBinarySearch;
        }
        int i3 = iBinarySearch + 1;
        while (i3 < i2 && this.hashes[i3] == i) {
            if (Intrinsics.areEqual(k, this.array[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iBinarySearch - 1; i4 >= 0 && this.hashes[i4] == i; i4--) {
            if (Intrinsics.areEqual(k, this.array[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public V put(K k, V v) {
        int iHashCode;
        int iIndexOfNull;
        int i = this.size;
        if (k != null) {
            iHashCode = k.hashCode();
            iIndexOfNull = indexOf(k, iHashCode);
        } else {
            iHashCode = 0;
            iIndexOfNull = indexOfNull();
        }
        if (iIndexOfNull >= 0) {
            int i2 = (iIndexOfNull << 1) + 1;
            Object[] objArr = this.array;
            V v2 = (V) objArr[i2];
            objArr[i2] = v;
            return v2;
        }
        int i3 = ~iIndexOfNull;
        int[] iArr = this.hashes;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i4);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i4 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.array = objArrCopyOf;
            if (i != this.size) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.hashes;
            int i5 = i3 + 1;
            ArraysKt.copyInto(iArr2, iArr2, i5, i3, i);
            Object[] objArr2 = this.array;
            ArraysKt.copyInto(objArr2, objArr2, i5 << 1, i3 << 1, this.size << 1);
        }
        int i6 = this.size;
        if (i == i6) {
            int[] iArr3 = this.hashes;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.array;
                int i7 = i3 << 1;
                objArr3[i7] = k;
                objArr3[i7 + 1] = v;
                this.size = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public boolean replace(K k, V v, V v2) {
        int iIndexOfKey = indexOfKey(k);
        if (iIndexOfKey >= 0 && Intrinsics.areEqual(v, valueAt(iIndexOfKey))) {
            setValueAt(iIndexOfKey, v2);
            return true;
        }
        return false;
    }
}
