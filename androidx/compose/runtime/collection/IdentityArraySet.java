package androidx.compose.runtime.collection;

import X.C0FQR;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes54.dex */
public final class IdentityArraySet<T> implements Set<T>, KMappedMarker {
    public int a;
    public Object[] b = new Object[16];

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.a;
    }

    public final boolean LIZLLL() {
        if (this.a > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        if (this.a == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return new C0FQR(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        ArraysKt___ArraysJvmKt.fill$default(this.b, (Object) null, 0, 0, 6, (Object) null);
        this.a = 0;
    }

    public final String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(this, null, "[", "]", 0, null, AFLambdaS360S0000000_8.get$arr$(53), 25, null);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj == null || LIZ(obj) < 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(T t2) {
        int iLIZ;
        int i = this.a;
        Object[] objArr = this.b;
        if (i > 0) {
            iLIZ = LIZ(t2);
            if (iLIZ >= 0) {
                return false;
            }
        } else {
            iLIZ = -1;
        }
        int i2 = -(iLIZ + 1);
        if (i == objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            ArraysKt.copyInto(objArr, objArr2, i2 + 1, i2, i);
            ArraysKt.copyInto$default(objArr, objArr2, 0, 0, i2, 6, (Object) null);
            this.b = objArr2;
        } else {
            ArraysKt.copyInto(objArr, objArr, i2 + 1, i2, i);
        }
        this.b[i2] = t2;
        this.a++;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> collection) {
        if (!(collection instanceof Collection) || !collection.isEmpty()) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(T t2) {
        if (t2 == null) {
            return false;
        }
        int iLIZ = LIZ(t2);
        Object[] objArr = this.b;
        int i = this.a;
        if (iLIZ < 0) {
            return false;
        }
        int i2 = i - 1;
        if (iLIZ < i2) {
            ArraysKt.copyInto(objArr, objArr, iLIZ, iLIZ + 1, i);
        }
        objArr[i2] = null;
        this.a--;
        return true;
    }

    public final int LIZ(Object obj) {
        Object obj2;
        int i = this.a - 1;
        int iIdentityHashCode = System.identityHashCode(obj);
        Object[] objArr = this.b;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            Object obj3 = objArr[i3];
            int iIdentityHashCode2 = System.identityHashCode(obj3);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i2 = i3 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj3 == obj) {
                        return i3;
                    }
                    Object[] objArr2 = this.b;
                    int i4 = this.a;
                    for (int i5 = i3 - 1; -1 < i5; i5--) {
                        Object obj4 = objArr2[i5];
                        if (obj4 != obj) {
                            if (System.identityHashCode(obj4) != iIdentityHashCode) {
                                break;
                            }
                        } else {
                            return i5;
                        }
                    }
                    do {
                        i3++;
                        if (i3 < i4) {
                            obj2 = objArr2[i3];
                            if (obj2 == obj) {
                                return i3;
                            }
                        } else {
                            return -(i4 + 1);
                        }
                    } while (System.identityHashCode(obj2) == iIdentityHashCode);
                    return -(i3 + 1);
                }
                i = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x008f, code lost:
    
        r11 = r11 - 1;
     */
    @Override // java.util.Set, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addAll(java.util.Collection<? extends T> r14) {
        /*
            r13 = this;
            androidx.compose.runtime.collection.IdentityArraySet r14 = (androidx.compose.runtime.collection.IdentityArraySet) r14
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto L9
            return
        L9:
            java.lang.Object[] r10 = r13.b
            java.lang.Object[] r9 = r14.b
            int r8 = r13.a
            int r11 = r14.a
            int r7 = r8 + r11
            int r0 = r10.length
            r3 = 1
            r6 = 0
            if (r0 >= r7) goto L3b
            r2 = 1
        L19:
            if (r8 == 0) goto L39
            int r0 = r8 + (-1)
            r0 = r10[r0]
            int r1 = java.lang.System.identityHashCode(r0)
            r0 = r9[r6]
            int r0 = java.lang.System.identityHashCode(r0)
            if (r1 < r0) goto L39
            r0 = 0
        L2c:
            if (r2 != 0) goto L3d
            if (r0 == 0) goto L47
            kotlin.collections.ArraysKt.copyInto(r9, r10, r8, r6, r11)
            int r0 = r13.a
            int r0 = r0 + r11
            r13.a = r0
            return
        L39:
            r0 = 1
            goto L2c
        L3b:
            r2 = 0
            goto L19
        L3d:
            if (r8 <= r11) goto L44
            int r0 = r8 * 2
        L41:
            java.lang.Object[] r5 = new java.lang.Object[r0]
            goto L48
        L44:
            int r0 = r11 * 2
            goto L41
        L47:
            r5 = r10
        L48:
            int r8 = r8 - r3
            int r11 = r11 - r3
            int r12 = r7 + (-1)
        L4c:
            if (r8 >= 0) goto L5b
            if (r11 < 0) goto L98
            int r0 = r11 + (-1)
            r1 = r9[r11]
        L54:
            int r2 = r12 + (-1)
            r5[r12] = r1
            r11 = r0
            r12 = r2
            goto L4c
        L5b:
            if (r11 >= 0) goto L64
            int r2 = r8 + (-1)
            r1 = r10[r8]
            r0 = r11
            r8 = r2
            goto L54
        L64:
            r1 = r10[r8]
            r4 = r9[r11]
            int r0 = java.lang.System.identityHashCode(r1)
            int r3 = java.lang.System.identityHashCode(r4)
            if (r0 <= r3) goto L76
            int r8 = r8 + (-1)
        L74:
            r0 = r11
            goto L54
        L76:
            if (r0 < r3) goto L94
            if (r1 != r4) goto L7f
            int r8 = r8 + (-1)
            int r11 = r11 + (-1)
            goto L74
        L7f:
            int r0 = r8 + (-1)
        L81:
            if (r0 < 0) goto L94
            int r2 = r0 + (-1)
            r1 = r10[r0]
            int r0 = java.lang.System.identityHashCode(r1)
            if (r0 != r3) goto L94
            if (r4 != r1) goto L92
            int r11 = r11 + (-1)
            goto L5b
        L92:
            r0 = r2
            goto L81
        L94:
            int r0 = r11 + (-1)
            r1 = r4
            goto L54
        L98:
            if (r12 < 0) goto L9f
            int r0 = r12 + 1
            kotlin.collections.ArraysKt.copyInto(r5, r5, r6, r0, r7)
        L9f:
            int r0 = r12 + 1
            int r1 = r7 - r0
            r0 = 0
            kotlin.collections.ArraysKt.fill(r5, r0, r1, r7)
            r13.b = r5
            r13.a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.collection.IdentityArraySet.addAll(java.util.Collection):void");
    }
}
