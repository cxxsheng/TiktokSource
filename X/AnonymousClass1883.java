package X;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.1883, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class AnonymousClass1883<K, V, T> implements Iterator<T>, KMappedMarker {
    public final AnonymousClass1886<K, V, T>[] a;
    public int b;
    public boolean c = true;

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    @Override // java.util.Iterator
    public T next() {
        if (this.c) {
            T next = this.a[this.b].next();
            LIZ();
            return next;
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r6 = this;
            X.1886<K, V, T>[] r0 = r6.a
            int r3 = r6.b
            r0 = r0[r3]
            int r1 = r0.c
            int r0 = r0.b
            r2 = 0
            if (r1 >= r0) goto Le
            return
        Le:
            r5 = -1
            if (r5 >= r3) goto L4b
            int r0 = r6.LIZLLL(r3)
            if (r0 != r5) goto L2a
            X.1886<K, V, T>[] r0 = r6.a
            r4 = r0[r3]
            int r1 = r4.c
            java.lang.Object[] r0 = r4.a
            int r0 = r0.length
            if (r1 >= r0) goto L2f
            int r0 = r1 + 1
            r4.c = r0
            int r0 = r6.LIZLLL(r3)
        L2a:
            if (r0 == r5) goto L2f
            r6.b = r0
            return
        L2f:
            if (r3 <= 0) goto L3d
            X.1886<K, V, T>[] r1 = r6.a
            int r0 = r3 + (-1)
            r1 = r1[r0]
            int r0 = r1.c
            int r0 = r0 + 1
            r1.c = r0
        L3d:
            X.1886<K, V, T>[] r0 = r6.a
            r1 = r0[r3]
            X.181a r0 = X.C212583181a.LJ
            java.lang.Object[] r0 = r0.LIZLLL
            r1.LIZ(r2, r2, r0)
            int r3 = r3 + (-1)
            goto Le
        L4b:
            r6.c = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1883.LIZ():void");
    }

    public final int LIZLLL(int i) {
        AnonymousClass1886<K, V, T> anonymousClass1886 = this.a[i];
        int i2 = anonymousClass1886.c;
        if (i2 < anonymousClass1886.b) {
            return i;
        }
        Object[] objArr = anonymousClass1886.a;
        if (i2 < objArr.length) {
            Object obj = objArr[i2];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
            C212583181a c212583181a = (C212583181a) obj;
            if (i == 6) {
                AnonymousClass1886<K, V, T> anonymousClass18862 = this.a[7];
                Object[] objArr2 = c212583181a.LIZLLL;
                anonymousClass18862.LIZ(objArr2.length, 0, objArr2);
            } else {
                this.a[i + 1].LIZ(Integer.bitCount(c212583181a.LIZ) * 2, 0, c212583181a.LIZLLL);
            }
            return LIZLLL(i + 1);
        }
        return -1;
    }

    public AnonymousClass1883(C212583181a<K, V> c212583181a, AnonymousClass1886<K, V, T>[] anonymousClass1886Arr) {
        this.a = anonymousClass1886Arr;
        anonymousClass1886Arr[0].LIZ(Integer.bitCount(c212583181a.LIZ) * 2, 0, c212583181a.LIZLLL);
        this.b = 0;
        LIZ();
    }
}
