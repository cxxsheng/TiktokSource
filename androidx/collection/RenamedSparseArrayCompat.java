package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class RenamedSparseArrayCompat<E> implements Cloneable {
    public /* synthetic */ boolean garbage;
    public /* synthetic */ int[] keys;
    public /* synthetic */ int size;
    public /* synthetic */ Object[] values;

    public RenamedSparseArrayCompat() {
        this(10);
    }

    public final boolean getIsEmpty() {
        return isEmpty();
    }

    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public int size() {
        if (this.garbage) {
            SparseArrayCompatKt.gc(this);
        }
        return this.size;
    }

    public void clear() {
        int i = this.size;
        Object[] objArr = this.values;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public RenamedSparseArrayCompat<E> m60clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        RenamedSparseArrayCompat<E> renamedSparseArrayCompat = (RenamedSparseArrayCompat) objClone;
        renamedSparseArrayCompat.keys = (int[]) this.keys.clone();
        renamedSparseArrayCompat.values = (Object[]) this.values.clone();
        return renamedSparseArrayCompat;
    }

    public String toString() {
        if (size() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.size * 28);
        sb.append('{');
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(keyAt(i2));
            sb.append('=');
            E eValueAt = valueAt(i2);
            if (eValueAt != this) {
                sb.append(eValueAt);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        return string;
    }

    @Deprecated(message = "Alias for remove(int).", replaceWith = @ReplaceWith(expression = "remove(key)", imports = {}))
    public void delete(int i) {
        remove(i);
    }

    public void remove(int i) {
        SparseArrayCompatKt.commonRemove(this, i);
    }

    public boolean containsKey(int i) {
        if (indexOfKey(i) >= 0) {
            return true;
        }
        return false;
    }

    public E get(int i) {
        return (E) SparseArrayCompatKt.commonGet(this, i);
    }

    public int indexOfKey(int i) {
        if (this.garbage) {
            SparseArrayCompatKt.gc(this);
        }
        return ContainerHelpersKt.binarySearch(this.keys, this.size, i);
    }

    public int keyAt(int i) {
        if (this.garbage) {
            SparseArrayCompatKt.gc(this);
        }
        return this.keys[i];
    }

    public void removeAt(int i) {
        Object[] objArr = this.values;
        Object obj = objArr[i];
        Object obj2 = SparseArrayCompatKt.DELETED;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.garbage = true;
        }
    }

    public E valueAt(int i) {
        if (this.garbage) {
            SparseArrayCompatKt.gc(this);
        }
        return (E) this.values[i];
    }

    public RenamedSparseArrayCompat(int i) {
        if (i == 0) {
            this.keys = ContainerHelpersKt.EMPTY_INTS;
            this.values = ContainerHelpersKt.EMPTY_OBJECTS;
        } else {
            int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i);
            this.keys = new int[iIdealIntArraySize];
            this.values = new Object[iIdealIntArraySize];
        }
    }

    public boolean containsValue(E e) {
        if (this.garbage) {
            SparseArrayCompatKt.gc(this);
        }
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.values[i2] == e) {
                if (i2 < 0) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public int indexOfValue(E e) {
        if (this.garbage) {
            SparseArrayCompatKt.gc(this);
        }
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.values[i2] == e) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void putAll(androidx.collection.RenamedSparseArrayCompat<? extends E> r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r4 = r10.size()
            r3 = 0
        La:
            if (r3 >= r4) goto L96
            int r6 = r10.keyAt(r3)
            java.lang.Object r8 = r10.valueAt(r3)
            int[] r1 = r9.keys
            int r0 = r9.size
            int r1 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r1, r0, r6)
            if (r1 < 0) goto L25
            java.lang.Object[] r0 = r9.values
            r0[r1] = r8
        L22:
            int r3 = r3 + 1
            goto La
        L25:
            int r5 = ~r1
            int r7 = r9.size
            if (r5 >= r7) goto L39
            java.lang.Object[] r2 = r9.values
            r1 = r2[r5]
            java.lang.Object r0 = androidx.collection.SparseArrayCompatKt.DELETED
            if (r1 != r0) goto L39
            int[] r0 = r9.keys
            r0[r5] = r6
            r2[r5] = r8
            goto L22
        L39:
            boolean r0 = r9.garbage
            if (r0 == 0) goto L4e
            int[] r0 = r9.keys
            int r0 = r0.length
            if (r7 < r0) goto L4e
            androidx.collection.SparseArrayCompatKt.gc(r9)
            int[] r1 = r9.keys
            int r0 = r9.size
            int r0 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r1, r0, r6)
            int r5 = ~r0
        L4e:
            int r1 = r9.size
            int[] r0 = r9.keys
            int r0 = r0.length
            if (r1 < r0) goto L73
            int r0 = r1 + 1
            int r2 = androidx.collection.internal.ContainerHelpersKt.idealIntArraySize(r0)
            int[] r0 = r9.keys
            int[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String r1 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r9.keys = r0
            java.lang.Object[] r0 = r9.values
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r9.values = r0
        L73:
            int r1 = r9.size
            int r0 = r1 - r5
            if (r0 == 0) goto L87
            int[] r0 = r9.keys
            int r2 = r5 + 1
            kotlin.collections.ArraysKt.copyInto(r0, r0, r2, r5, r1)
            java.lang.Object[] r1 = r9.values
            int r0 = r9.size
            kotlin.collections.ArraysKt.copyInto(r1, r1, r2, r5, r0)
        L87:
            int[] r0 = r9.keys
            r0[r5] = r6
            java.lang.Object[] r0 = r9.values
            r0[r5] = r8
            int r0 = r9.size
            int r0 = r0 + 1
            r9.size = r0
            goto L22
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.RenamedSparseArrayCompat.putAll(androidx.collection.RenamedSparseArrayCompat):void");
    }

    public E get(int i, E e) {
        return (E) SparseArrayCompatKt.commonGet(this, i, e);
    }

    public void removeAtRange(int i, int i2) {
        int iMin = Math.min(i2, i + i2);
        while (i < iMin) {
            removeAt(i);
            i++;
        }
    }

    public E replace(int i, E e) {
        int iIndexOfKey = indexOfKey(i);
        if (iIndexOfKey >= 0) {
            Object[] objArr = this.values;
            E e2 = (E) objArr[iIndexOfKey];
            objArr[iIndexOfKey] = e;
            return e2;
        }
        return null;
    }

    public void setValueAt(int i, E e) {
        if (this.garbage) {
            SparseArrayCompatKt.gc(this);
        }
        this.values[i] = e;
    }

    public boolean remove(int i, Object obj) {
        int iIndexOfKey = indexOfKey(i);
        if (iIndexOfKey >= 0 && Intrinsics.areEqual(obj, valueAt(iIndexOfKey))) {
            removeAt(iIndexOfKey);
            return true;
        }
        return false;
    }

    public void append(int i, E e) {
        int i2 = this.size;
        if (i2 != 0 && i <= this.keys[i2 - 1]) {
            put(i, e);
            return;
        }
        if (this.garbage && i2 >= this.keys.length) {
            SparseArrayCompatKt.gc(this);
        }
        int i3 = this.size;
        if (i3 >= this.keys.length) {
            int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i3 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        this.keys[i3] = i;
        this.values[i3] = e;
        this.size = i3 + 1;
    }

    public void put(int i, E e) {
        int iBinarySearch = ContainerHelpersKt.binarySearch(this.keys, this.size, i);
        if (iBinarySearch >= 0) {
            this.values[iBinarySearch] = e;
            return;
        }
        int i2 = ~iBinarySearch;
        int i3 = this.size;
        if (i2 < i3) {
            Object[] objArr = this.values;
            if (objArr[i2] == SparseArrayCompatKt.DELETED) {
                this.keys[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (this.garbage && i3 >= this.keys.length) {
            SparseArrayCompatKt.gc(this);
            i2 = ~ContainerHelpersKt.binarySearch(this.keys, this.size, i);
        }
        int i4 = this.size;
        if (i4 >= this.keys.length) {
            int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i4 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        int i5 = this.size;
        if (i5 - i2 != 0) {
            int[] iArr = this.keys;
            int i6 = i2 + 1;
            ArraysKt.copyInto(iArr, iArr, i6, i2, i5);
            Object[] objArr2 = this.values;
            ArraysKt.copyInto(objArr2, objArr2, i6, i2, this.size);
        }
        this.keys[i2] = i;
        this.values[i2] = e;
        this.size++;
    }

    public E putIfAbsent(int i, E e) {
        E e2 = (E) SparseArrayCompatKt.commonGet(this, i);
        if (e2 == null) {
            int iBinarySearch = ContainerHelpersKt.binarySearch(this.keys, this.size, i);
            if (iBinarySearch >= 0) {
                this.values[iBinarySearch] = e;
            } else {
                int i2 = ~iBinarySearch;
                int i3 = this.size;
                if (i2 < i3) {
                    Object[] objArr = this.values;
                    if (objArr[i2] == SparseArrayCompatKt.DELETED) {
                        this.keys[i2] = i;
                        objArr[i2] = e;
                        return e2;
                    }
                }
                if (this.garbage && i3 >= this.keys.length) {
                    SparseArrayCompatKt.gc(this);
                    i2 = ~ContainerHelpersKt.binarySearch(this.keys, this.size, i);
                }
                int i4 = this.size;
                if (i4 >= this.keys.length) {
                    int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i4 + 1);
                    int[] iArrCopyOf = Arrays.copyOf(this.keys, iIdealIntArraySize);
                    Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
                    this.keys = iArrCopyOf;
                    Object[] objArrCopyOf = Arrays.copyOf(this.values, iIdealIntArraySize);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                    this.values = objArrCopyOf;
                }
                int i5 = this.size;
                if (i5 - i2 != 0) {
                    int[] iArr = this.keys;
                    int i6 = i2 + 1;
                    ArraysKt.copyInto(iArr, iArr, i6, i2, i5);
                    Object[] objArr2 = this.values;
                    ArraysKt.copyInto(objArr2, objArr2, i6, i2, this.size);
                }
                this.keys[i2] = i;
                this.values[i2] = e;
                this.size++;
                return e2;
            }
        }
        return e2;
    }

    public boolean replace(int i, E e, E e2) {
        int iIndexOfKey = indexOfKey(i);
        if (iIndexOfKey >= 0 && Intrinsics.areEqual(this.values[iIndexOfKey], e)) {
            this.values[iIndexOfKey] = e2;
            return true;
        }
        return false;
    }
}
