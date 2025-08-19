package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class SparseArrayCompatKt {
    public static final Object DELETED = new Object();

    public static final <E> boolean commonIsEmpty(RenamedSparseArrayCompat<E> renamedSparseArrayCompat) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        if (renamedSparseArrayCompat.size() == 0) {
            return true;
        }
        return false;
    }

    public static final <E> int commonSize(RenamedSparseArrayCompat<E> renamedSparseArrayCompat) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        if (renamedSparseArrayCompat.garbage) {
            gc(renamedSparseArrayCompat);
        }
        return renamedSparseArrayCompat.size;
    }

    public static final <E> void commonClear(RenamedSparseArrayCompat<E> renamedSparseArrayCompat) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        int i = renamedSparseArrayCompat.size;
        Object[] objArr = renamedSparseArrayCompat.values;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        renamedSparseArrayCompat.size = 0;
        renamedSparseArrayCompat.garbage = false;
    }

    public static final <E> void gc(RenamedSparseArrayCompat<E> renamedSparseArrayCompat) {
        int i = renamedSparseArrayCompat.size;
        int[] iArr = renamedSparseArrayCompat.keys;
        Object[] objArr = renamedSparseArrayCompat.values;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != DELETED) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        renamedSparseArrayCompat.garbage = false;
        renamedSparseArrayCompat.size = i2;
    }

    public static final <E> String commonToString(RenamedSparseArrayCompat<E> renamedSparseArrayCompat) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        if (renamedSparseArrayCompat.size() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(renamedSparseArrayCompat.size * 28);
        sb.append('{');
        int i = renamedSparseArrayCompat.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(renamedSparseArrayCompat.keyAt(i2));
            sb.append('=');
            E eValueAt = renamedSparseArrayCompat.valueAt(i2);
            if (eValueAt != renamedSparseArrayCompat) {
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

    public static final <E> boolean commonContainsKey(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        if (renamedSparseArrayCompat.indexOfKey(i) >= 0) {
            return true;
        }
        return false;
    }

    public static final <E> boolean commonContainsValue(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, E e) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        if (renamedSparseArrayCompat.garbage) {
            gc(renamedSparseArrayCompat);
        }
        int i = renamedSparseArrayCompat.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (renamedSparseArrayCompat.values[i2] == e) {
                if (i2 < 0) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static final <E> int commonIndexOfKey(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        if (renamedSparseArrayCompat.garbage) {
            gc(renamedSparseArrayCompat);
        }
        return ContainerHelpersKt.binarySearch(renamedSparseArrayCompat.keys, renamedSparseArrayCompat.size, i);
    }

    public static final <E> int commonIndexOfValue(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, E e) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        if (renamedSparseArrayCompat.garbage) {
            gc(renamedSparseArrayCompat);
        }
        int i = renamedSparseArrayCompat.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (renamedSparseArrayCompat.values[i2] == e) {
                return i2;
            }
        }
        return -1;
    }

    public static final <E> int commonKeyAt(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        if (renamedSparseArrayCompat.garbage) {
            gc(renamedSparseArrayCompat);
        }
        return renamedSparseArrayCompat.keys[i];
    }

    public static final <E> void commonRemoveAt(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        Object[] objArr = renamedSparseArrayCompat.values;
        Object obj = objArr[i];
        Object obj2 = DELETED;
        if (obj != obj2) {
            objArr[i] = obj2;
            renamedSparseArrayCompat.garbage = true;
        }
    }

    public static final <E> E commonValueAt(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        if (renamedSparseArrayCompat.garbage) {
            gc(renamedSparseArrayCompat);
        }
        return (E) renamedSparseArrayCompat.values[i];
    }

    public static final <E> E commonGet(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i) {
        E e;
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(renamedSparseArrayCompat.keys, renamedSparseArrayCompat.size, i);
        if (iBinarySearch < 0 || (e = (E) renamedSparseArrayCompat.values[iBinarySearch]) == DELETED) {
            return null;
        }
        return e;
    }

    public static final <E> void commonRemove(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(renamedSparseArrayCompat.keys, renamedSparseArrayCompat.size, i);
        if (iBinarySearch >= 0) {
            Object[] objArr = renamedSparseArrayCompat.values;
            Object obj = objArr[iBinarySearch];
            Object obj2 = DELETED;
            if (obj != obj2) {
                objArr[iBinarySearch] = obj2;
                renamedSparseArrayCompat.garbage = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <E> void commonPutAll(androidx.collection.RenamedSparseArrayCompat<E> r9, androidx.collection.RenamedSparseArrayCompat<? extends E> r10) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r4 = r10.size()
            r3 = 0
        Lf:
            if (r3 >= r4) goto L9b
            int r6 = r10.keyAt(r3)
            java.lang.Object r8 = r10.valueAt(r3)
            int[] r1 = r9.keys
            int r0 = r9.size
            int r1 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r1, r0, r6)
            if (r1 < 0) goto L2a
            java.lang.Object[] r0 = r9.values
            r0[r1] = r8
        L27:
            int r3 = r3 + 1
            goto Lf
        L2a:
            int r5 = ~r1
            int r7 = r9.size
            if (r5 >= r7) goto L3e
            java.lang.Object[] r2 = r9.values
            r1 = r2[r5]
            java.lang.Object r0 = androidx.collection.SparseArrayCompatKt.DELETED
            if (r1 != r0) goto L3e
            int[] r0 = r9.keys
            r0[r5] = r6
            r2[r5] = r8
            goto L27
        L3e:
            boolean r0 = r9.garbage
            if (r0 == 0) goto L53
            int[] r0 = r9.keys
            int r0 = r0.length
            if (r7 < r0) goto L53
            gc(r9)
            int[] r1 = r9.keys
            int r0 = r9.size
            int r0 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r1, r0, r6)
            int r5 = ~r0
        L53:
            int r1 = r9.size
            int[] r0 = r9.keys
            int r0 = r0.length
            if (r1 < r0) goto L78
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
        L78:
            int r1 = r9.size
            int r0 = r1 - r5
            if (r0 == 0) goto L8c
            int[] r0 = r9.keys
            int r2 = r5 + 1
            kotlin.collections.ArraysKt.copyInto(r0, r0, r2, r5, r1)
            java.lang.Object[] r1 = r9.values
            int r0 = r9.size
            kotlin.collections.ArraysKt.copyInto(r1, r1, r2, r5, r0)
        L8c:
            int[] r0 = r9.keys
            r0[r5] = r6
            java.lang.Object[] r0 = r9.values
            r0[r5] = r8
            int r0 = r9.size
            int r0 = r0 + 1
            r9.size = r0
            goto L27
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SparseArrayCompatKt.commonPutAll(androidx.collection.RenamedSparseArrayCompat, androidx.collection.RenamedSparseArrayCompat):void");
    }

    public static final <E> E commonGet(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i, E e) {
        E e2;
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(renamedSparseArrayCompat.keys, renamedSparseArrayCompat.size, i);
        if (iBinarySearch >= 0 && (e2 = (E) renamedSparseArrayCompat.values[iBinarySearch]) != DELETED) {
            return e2;
        }
        return e;
    }

    public static final <E> boolean commonRemove(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i, Object obj) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        int iIndexOfKey = renamedSparseArrayCompat.indexOfKey(i);
        if (iIndexOfKey >= 0 && Intrinsics.areEqual(obj, renamedSparseArrayCompat.valueAt(iIndexOfKey))) {
            renamedSparseArrayCompat.removeAt(iIndexOfKey);
            return true;
        }
        return false;
    }

    public static final <E> void commonRemoveAtRange(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i, int i2) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        int iMin = Math.min(i2, i + i2);
        while (i < iMin) {
            renamedSparseArrayCompat.removeAt(i);
            i++;
        }
    }

    public static final <E> E commonReplace(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i, E e) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        int iIndexOfKey = renamedSparseArrayCompat.indexOfKey(i);
        if (iIndexOfKey >= 0) {
            Object[] objArr = renamedSparseArrayCompat.values;
            E e2 = (E) objArr[iIndexOfKey];
            objArr[iIndexOfKey] = e;
            return e2;
        }
        return null;
    }

    public static final <E> void commonSetValueAt(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i, E e) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        if (renamedSparseArrayCompat.garbage) {
            gc(renamedSparseArrayCompat);
        }
        renamedSparseArrayCompat.values[i] = e;
    }

    public static final <E, T extends E> T internalGet(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i, T t2) {
        T t3;
        int iBinarySearch = ContainerHelpersKt.binarySearch(renamedSparseArrayCompat.keys, renamedSparseArrayCompat.size, i);
        if (iBinarySearch >= 0 && (t3 = (T) renamedSparseArrayCompat.values[iBinarySearch]) != DELETED) {
            return t3;
        }
        return t2;
    }

    public static final <E> void commonAppend(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i, E e) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        int i2 = renamedSparseArrayCompat.size;
        if (i2 != 0 && i <= renamedSparseArrayCompat.keys[i2 - 1]) {
            renamedSparseArrayCompat.put(i, e);
            return;
        }
        if (renamedSparseArrayCompat.garbage && i2 >= renamedSparseArrayCompat.keys.length) {
            gc(renamedSparseArrayCompat);
        }
        int i3 = renamedSparseArrayCompat.size;
        if (i3 >= renamedSparseArrayCompat.keys.length) {
            int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i3 + 1);
            int[] iArrCopyOf = Arrays.copyOf(renamedSparseArrayCompat.keys, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            renamedSparseArrayCompat.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(renamedSparseArrayCompat.values, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            renamedSparseArrayCompat.values = objArrCopyOf;
        }
        renamedSparseArrayCompat.keys[i3] = i;
        renamedSparseArrayCompat.values[i3] = e;
        renamedSparseArrayCompat.size = i3 + 1;
    }

    public static final <E> void commonPut(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i, E e) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        int iBinarySearch = ContainerHelpersKt.binarySearch(renamedSparseArrayCompat.keys, renamedSparseArrayCompat.size, i);
        if (iBinarySearch >= 0) {
            renamedSparseArrayCompat.values[iBinarySearch] = e;
            return;
        }
        int i2 = ~iBinarySearch;
        int i3 = renamedSparseArrayCompat.size;
        if (i2 < i3) {
            Object[] objArr = renamedSparseArrayCompat.values;
            if (objArr[i2] == DELETED) {
                renamedSparseArrayCompat.keys[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (renamedSparseArrayCompat.garbage && i3 >= renamedSparseArrayCompat.keys.length) {
            gc(renamedSparseArrayCompat);
            i2 = ~ContainerHelpersKt.binarySearch(renamedSparseArrayCompat.keys, renamedSparseArrayCompat.size, i);
        }
        int i4 = renamedSparseArrayCompat.size;
        if (i4 >= renamedSparseArrayCompat.keys.length) {
            int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i4 + 1);
            int[] iArrCopyOf = Arrays.copyOf(renamedSparseArrayCompat.keys, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            renamedSparseArrayCompat.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(renamedSparseArrayCompat.values, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            renamedSparseArrayCompat.values = objArrCopyOf;
        }
        int i5 = renamedSparseArrayCompat.size;
        if (i5 - i2 != 0) {
            int[] iArr = renamedSparseArrayCompat.keys;
            int i6 = i2 + 1;
            ArraysKt.copyInto(iArr, iArr, i6, i2, i5);
            Object[] objArr2 = renamedSparseArrayCompat.values;
            ArraysKt.copyInto(objArr2, objArr2, i6, i2, renamedSparseArrayCompat.size);
        }
        renamedSparseArrayCompat.keys[i2] = i;
        renamedSparseArrayCompat.values[i2] = e;
        renamedSparseArrayCompat.size++;
    }

    public static final <E> E commonPutIfAbsent(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i, E e) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        E e2 = (E) commonGet(renamedSparseArrayCompat, i);
        if (e2 == null) {
            int iBinarySearch = ContainerHelpersKt.binarySearch(renamedSparseArrayCompat.keys, renamedSparseArrayCompat.size, i);
            if (iBinarySearch >= 0) {
                renamedSparseArrayCompat.values[iBinarySearch] = e;
            } else {
                int i2 = ~iBinarySearch;
                int i3 = renamedSparseArrayCompat.size;
                if (i2 < i3) {
                    Object[] objArr = renamedSparseArrayCompat.values;
                    if (objArr[i2] == DELETED) {
                        renamedSparseArrayCompat.keys[i2] = i;
                        objArr[i2] = e;
                        return e2;
                    }
                }
                if (renamedSparseArrayCompat.garbage && i3 >= renamedSparseArrayCompat.keys.length) {
                    gc(renamedSparseArrayCompat);
                    i2 = ~ContainerHelpersKt.binarySearch(renamedSparseArrayCompat.keys, renamedSparseArrayCompat.size, i);
                }
                int i4 = renamedSparseArrayCompat.size;
                if (i4 >= renamedSparseArrayCompat.keys.length) {
                    int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i4 + 1);
                    int[] iArrCopyOf = Arrays.copyOf(renamedSparseArrayCompat.keys, iIdealIntArraySize);
                    Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
                    renamedSparseArrayCompat.keys = iArrCopyOf;
                    Object[] objArrCopyOf = Arrays.copyOf(renamedSparseArrayCompat.values, iIdealIntArraySize);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                    renamedSparseArrayCompat.values = objArrCopyOf;
                }
                int i5 = renamedSparseArrayCompat.size;
                if (i5 - i2 != 0) {
                    int[] iArr = renamedSparseArrayCompat.keys;
                    int i6 = i2 + 1;
                    ArraysKt.copyInto(iArr, iArr, i6, i2, i5);
                    Object[] objArr2 = renamedSparseArrayCompat.values;
                    ArraysKt.copyInto(objArr2, objArr2, i6, i2, renamedSparseArrayCompat.size);
                }
                renamedSparseArrayCompat.keys[i2] = i;
                renamedSparseArrayCompat.values[i2] = e;
                renamedSparseArrayCompat.size++;
                return e2;
            }
        }
        return e2;
    }

    public static final <E> boolean commonReplace(RenamedSparseArrayCompat<E> renamedSparseArrayCompat, int i, E e, E e2) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        int iIndexOfKey = renamedSparseArrayCompat.indexOfKey(i);
        if (iIndexOfKey >= 0 && Intrinsics.areEqual(renamedSparseArrayCompat.values[iIndexOfKey], e)) {
            renamedSparseArrayCompat.values[iIndexOfKey] = e2;
            return true;
        }
        return false;
    }
}
