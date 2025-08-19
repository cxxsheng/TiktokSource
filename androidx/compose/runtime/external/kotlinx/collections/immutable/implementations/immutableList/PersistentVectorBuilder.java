package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import X.AnonymousClass1819;
import X.C181B;
import X.C181C;
import X.C181D;
import X.C181E;
import X.C181G;
import X.C181H;
import X.C181L;
import X.InterfaceC394220FQz;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes39.dex */
public final class PersistentVectorBuilder<E> extends AbstractMutableList<E> implements Collection, KMutableCollection {
    public InterfaceC394220FQz<? extends E> a;
    public Object[] b;
    public Object[] c;
    public int d;
    public C181L e = new C181L();
    public Object[] f;
    public Object[] g;
    public int h;

    public final int LJ() {
        return ((AbstractList) this).modCount;
    }

    @Override // kotlin.collections.AbstractMutableList
    public final int getSize() {
        return this.h;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    public final Object[] LJIILLIIL() {
        Object[] objArr = new Object[33];
        objArr[32] = this.e;
        return objArr;
    }

    public final int LJJIJLIJ() {
        int size = size();
        if (size > 32) {
            return size - ((size - 1) & (-32));
        }
        return size;
    }

    public final int LJJIJIIJIL() {
        if (size() <= 32) {
            return 0;
        }
        return (size() - 1) & (-32);
    }

    public final InterfaceC394220FQz<E> LIZ() {
        C181C c181c;
        Object[] objArr = this.f;
        if (objArr == this.b && this.g == this.c) {
            c181c = this.a;
        } else {
            this.e = new C181L();
            this.b = objArr;
            Object[] objArr2 = this.g;
            this.c = objArr2;
            if (objArr == null) {
                if (objArr2.length == 0) {
                    c181c = C181B.b;
                } else {
                    Object[] objArrCopyOf = Arrays.copyOf(this.g, size());
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                    c181c = new C181B(objArrCopyOf);
                }
            } else {
                Object[] objArr3 = this.f;
                Intrinsics.checkNotNull(objArr3);
                c181c = new C181C(size(), this.d, objArr3, this.g);
            }
        }
        this.a = c181c;
        return (InterfaceC394220FQz<E>) c181c;
    }

    public final Object[] LJIIZILJ(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.e;
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator(int i) {
        AnonymousClass1819.LIZIZ(i, size());
        return new C181E(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<? extends Object> collection) {
        return LJJIIZI(new ALambdaS897S0100000_13(collection, 1));
    }

    public final boolean LJIIJ(Object[] objArr) {
        if (objArr.length == 33 && objArr[32] == this.e) {
            return true;
        }
        return false;
    }

    public final C181H LJIIJJI(final int i) {
        final Object[] objArr = this.f;
        if (objArr != null) {
            int iLJJIJIIJIL = LJJIJIIJIL() >> 5;
            AnonymousClass1819.LIZIZ(i, iLJJIJIIJIL);
            int i2 = this.d;
            if (i2 == 0) {
                return new C181H<E>(objArr, i) { // from class: X.181J
                    public final E c;

                    @Override // java.util.ListIterator, java.util.Iterator
                    public final E next() {
                        if (hasNext()) {
                            this.a++;
                            return this.c;
                        }
                        throw new NoSuchElementException();
                    }

                    @Override // java.util.ListIterator
                    public final E previous() {
                        if (hasPrevious()) {
                            this.a--;
                            return this.c;
                        }
                        throw new NoSuchElementException();
                    }

                    {
                        super(i, 1);
                        this.c = objArr;
                    }
                };
            }
            return new C181G(i, iLJJIJIIJIL, i2 / 5, objArr);
        }
        "Invalid root".toString();
        throw new IllegalStateException("Invalid root");
    }

    public final Object[] LJIIL(Object[] objArr) {
        if (objArr == null) {
            return LJIILLIIL();
        }
        if (LJIIJ(objArr)) {
            return objArr;
        }
        Object[] objArrLJIILLIIL = LJIILLIIL();
        ArraysKt.copyInto$default(objArr, objArrLJIILLIIL, 0, 0, RangesKt___RangesKt.coerceAtMost(objArr.length, 32), 6, (Object) null);
        return objArrLJIILLIIL;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        ((AbstractList) this).modCount++;
        int iLJJIJLIJ = LJJIJLIJ();
        if (iLJJIJLIJ < 32) {
            Object[] objArrLJIIL = LJIIL(this.g);
            objArrLJIIL[iLJJIJLIJ] = e;
            this.g = objArrLJIIL;
            this.h = size() + 1;
            return true;
        }
        LJJIFFI(this.f, this.g, LJIIZILJ(e));
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        Object[] objArr;
        AnonymousClass1819.LIZ(i, size());
        if (LJJIJIIJIL() <= i) {
            objArr = this.g;
        } else {
            objArr = this.f;
            Intrinsics.checkNotNull(objArr);
            for (int i2 = this.d; i2 > 0; i2 -= 5) {
                Object obj = objArr[(i >> i2) & 31];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return (E) objArr[i & 31];
    }

    @Override // kotlin.collections.AbstractMutableList
    public final E removeAt(int i) {
        AnonymousClass1819.LIZ(i, size());
        ((AbstractList) this).modCount++;
        int iLJJIJIIJIL = LJJIJIIJIL();
        if (i >= iLJJIJIIJIL) {
            return (E) LJJIJIIJI(iLJJIJIIJIL, this.d, i - iLJJIJIIJIL, this.f);
        }
        C181D c181d = new C181D(this.g[0]);
        Object[] objArr = this.f;
        Intrinsics.checkNotNull(objArr);
        LJJIJIIJI(iLJJIJIIJIL, this.d, 0, LJJIJ(objArr, this.d, i, c181d));
        return (E) c181d.LIZ;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iLJJIJLIJ = LJJIJLIJ();
        Iterator<? extends E> it = collection.iterator();
        if (32 - iLJJIJLIJ >= collection.size()) {
            Object[] objArrLJIIL = LJIIL(this.g);
            LIZLLL(objArrLJIIL, iLJJIJLIJ, it);
            this.g = objArrLJIIL;
            this.h = size() + collection.size();
            return true;
        }
        int size = ((collection.size() + iLJJIJLIJ) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrLJIIL2 = LJIIL(this.g);
        LIZLLL(objArrLJIIL2, iLJJIJLIJ, it);
        objArr[0] = objArrLJIIL2;
        for (int i = 1; i < size; i++) {
            Object[] objArrLJIILLIIL = LJIILLIIL();
            LIZLLL(objArrLJIILLIIL, 0, it);
            objArr[i] = objArrLJIILLIIL;
        }
        this.f = LJJI(this.f, LJJIJIIJIL(), objArr);
        Object[] objArrLJIILLIIL2 = LJIILLIIL();
        LIZLLL(objArrLJIILLIIL2, 0, it);
        this.g = objArrLJIILLIIL2;
        this.h = size() + collection.size();
        return true;
    }

    public final boolean LJJIIZI(Function1<? super E, Boolean> function1) {
        Object[] objArrLJIL;
        int i;
        PersistentVectorBuilder persistentVectorBuilder = this;
        int iLJJIJLIJ = persistentVectorBuilder.LJJIJLIJ();
        Object[] objArrLJIJ = null;
        C181D c181d = new C181D(null);
        if (persistentVectorBuilder.f == null) {
            if (persistentVectorBuilder.LJJIIZ(function1, iLJJIJLIJ, c181d) == iLJJIJLIJ) {
                return false;
            }
        } else {
            C181H c181hLJIIJJI = persistentVectorBuilder.LJIIJJI(0);
            while (true) {
                if (!c181hLJIIJJI.hasNext()) {
                    break;
                }
                int iLJJIIJZLJL = persistentVectorBuilder.LJJIIJZLJL(function1, (Object[]) c181hLJIIJJI.next(), 32, c181d);
                if (iLJJIIJZLJL != 32) {
                    if (iLJJIIJZLJL != 32) {
                        int i2 = (c181hLJIIJJI.a - 1) << 5;
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        while (c181hLJIIJJI.hasNext()) {
                            iLJJIIJZLJL = persistentVectorBuilder.LJJIII(function1, (Object[]) c181hLJIIJJI.next(), 32, iLJJIIJZLJL, c181d, arrayList2, arrayList);
                        }
                        Object[] objArr = persistentVectorBuilder.g;
                        persistentVectorBuilder = persistentVectorBuilder;
                        int iLJJIII = persistentVectorBuilder.LJJIII(function1, objArr, iLJJIJLIJ, iLJJIIJZLJL, c181d, arrayList2, arrayList);
                        Object obj = c181d.LIZ;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        Object[] objArr2 = (Object[]) obj;
                        ArraysKt___ArraysJvmKt.fill(objArr2, (Object) null, iLJJIII, 32);
                        if (arrayList.isEmpty()) {
                            objArrLJIL = persistentVectorBuilder.f;
                            Intrinsics.checkNotNull(objArrLJIL);
                        } else {
                            objArrLJIL = persistentVectorBuilder.LJIL(persistentVectorBuilder.f, i2, persistentVectorBuilder.d, arrayList.iterator());
                        }
                        int size = i2 + (arrayList.size() << 5);
                        if ((size & 31) == 0) {
                            if (size == 0) {
                                persistentVectorBuilder.d = 0;
                            } else {
                                int i3 = size - 1;
                                while (true) {
                                    i = persistentVectorBuilder.d;
                                    if ((i3 >> i) != 0) {
                                        break;
                                    }
                                    persistentVectorBuilder.d = i - 5;
                                    Object[] objArr3 = objArrLJIL[0];
                                    Intrinsics.checkNotNull(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                                    objArrLJIL = objArr3;
                                }
                                objArrLJIJ = persistentVectorBuilder.LJIJ(i3, i, objArrLJIL);
                            }
                            persistentVectorBuilder.f = objArrLJIJ;
                            persistentVectorBuilder.g = objArr2;
                            persistentVectorBuilder.h = size + iLJJIII;
                        } else {
                            "invalid size".toString();
                            throw new IllegalArgumentException("invalid size");
                        }
                    }
                }
            }
            int iLJJIIZ = persistentVectorBuilder.LJJIIZ(function1, iLJJIJLIJ, c181d);
            if (iLJJIIZ == 0) {
                persistentVectorBuilder.LJIJJLI(persistentVectorBuilder.size(), persistentVectorBuilder.d, persistentVectorBuilder.f);
            }
            if (iLJJIIZ == iLJJIJLIJ) {
                return false;
            }
        }
        ((AbstractList) persistentVectorBuilder).modCount++;
        return true;
    }

    public final Object[] LJIILJJIL(int i, Object[] objArr) {
        if (LJIIJ(objArr)) {
            ArraysKt.copyInto(objArr, objArr, i, 0, 32 - i);
            return objArr;
        }
        Object[] objArrLJIILLIIL = LJIILLIIL();
        ArraysKt.copyInto(objArr, objArrLJIILLIIL, i, 0, 32 - i);
        return objArrLJIILLIIL;
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        AnonymousClass1819.LIZ(i, size());
        if (LJJIJIIJIL() <= i) {
            Object[] objArrLJIIL = LJIIL(this.g);
            if (objArrLJIIL != this.g) {
                ((AbstractList) this).modCount++;
            }
            int i2 = i & 31;
            E e2 = (E) objArrLJIIL[i2];
            objArrLJIIL[i2] = e;
            this.g = objArrLJIIL;
            return e2;
        }
        C181D c181d = new C181D(null);
        Object[] objArr = this.f;
        Intrinsics.checkNotNull(objArr);
        this.f = LJJIJIL(objArr, this.d, i, e, c181d);
        return (E) c181d.LIZ;
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        AnonymousClass1819.LIZIZ(i, size());
        if (i == size()) {
            add(e);
            return;
        }
        ((AbstractList) this).modCount++;
        int iLJJIJIIJIL = LJJIJIIJIL();
        if (i >= iLJJIJIIJIL) {
            LJIIIZ(i - iLJJIJIIJIL, e, this.f);
            return;
        }
        C181D c181d = new C181D(null);
        Object[] objArr = this.f;
        Intrinsics.checkNotNull(objArr);
        LJIIIZ(0, c181d.LIZ, LJIIIIZZ(objArr, this.d, i, e, c181d));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends E> collection) {
        Object[] objArrLJIILLIIL;
        AnonymousClass1819.LIZIZ(i, size());
        if (i == size()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = (((size() - i2) + collection.size()) - 1) / 32;
        if (size == 0) {
            LJJIJIIJIL();
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.g;
            Object[] objArrLJIIL = LJIIL(objArr);
            ArraysKt.copyInto(objArr, objArrLJIIL, size2 + 1, i3, LJJIJLIJ());
            LIZLLL(objArrLJIIL, i3, collection.iterator());
            this.g = objArrLJIIL;
            this.h = size() + collection.size();
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iLJJIJLIJ = LJJIJLIJ();
        int size3 = size() + collection.size();
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= LJJIJIIJIL()) {
            objArrLJIILLIIL = LJIILLIIL();
            LJJIJL(collection, i, this.g, iLJJIJLIJ, objArr2, size, objArrLJIILLIIL);
        } else if (size3 > iLJJIJLIJ) {
            int i4 = size3 - iLJJIJLIJ;
            objArrLJIILLIIL = LJIILJJIL(i4, this.g);
            LJI(collection, i, i4, objArr2, size, objArrLJIILLIIL);
        } else {
            Object[] objArr3 = this.g;
            objArrLJIILLIIL = LJIILLIIL();
            int i5 = iLJJIJLIJ - size3;
            ArraysKt.copyInto(objArr3, objArrLJIILLIIL, 0, i5, iLJJIJLIJ);
            int i6 = 32 - i5;
            Object[] objArrLJIILJJIL = LJIILJJIL(i6, this.g);
            int i7 = size - 1;
            objArr2[i7] = objArrLJIILJJIL;
            LJI(collection, i, i6, objArr2, i7, objArrLJIILJJIL);
        }
        this.f = LJJI(this.f, i2, objArr2);
        this.g = objArrLJIILLIIL;
        this.h = size() + collection.size();
        return true;
    }

    public static void LIZLLL(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final Object[] LJJII(Object[] objArr, Object[] objArr2, int i) {
        int size = ((size() - 1) >> i) & 31;
        Object[] objArrLJIIL = LJIIL(objArr);
        if (i == 5) {
            objArrLJIIL[size] = objArr2;
            return objArrLJIIL;
        }
        objArrLJIIL[size] = LJJII((Object[]) objArrLJIIL[size], objArr2, i - 5);
        return objArrLJIIL;
    }

    public final void LJIIIZ(int i, Object obj, Object[] objArr) {
        int iLJJIJLIJ = LJJIJLIJ();
        Object[] objArrLJIIL = LJIIL(this.g);
        if (iLJJIJLIJ < 32) {
            ArraysKt.copyInto(this.g, objArrLJIIL, i + 1, i, iLJJIJLIJ);
            objArrLJIIL[i] = obj;
            this.f = objArr;
            this.g = objArrLJIIL;
            this.h = size() + 1;
            return;
        }
        Object[] objArr2 = this.g;
        Object obj2 = objArr2[31];
        ArraysKt.copyInto(objArr2, objArrLJIIL, i + 1, i, 31);
        objArrLJIIL[i] = obj;
        LJJIFFI(objArr, objArrLJIIL, LJIIZILJ(obj2));
    }

    public final Object[] LJJI(Object[] objArr, int i, Object[][] objArr2) {
        Object[] objArrLJIIL;
        Iterator<Object[]> it = ArrayIteratorKt.iterator(objArr2);
        int i2 = i >> 5;
        int i3 = this.d;
        if (i2 < (1 << i3)) {
            objArrLJIIL = LJIL(objArr, i, i3, it);
        } else {
            objArrLJIIL = LJIIL(objArr);
        }
        while (it.hasNext()) {
            this.d += 5;
            objArrLJIIL = LJIIZILJ(objArrLJIIL);
            int i4 = this.d;
            LJIL(objArrLJIIL, 1 << i4, i4, it);
        }
        return objArrLJIIL;
    }

    public final int LJJIIZ(Function1<? super E, Boolean> function1, int i, C181D c181d) {
        int iLJJIIJZLJL = LJJIIJZLJL(function1, this.g, i, c181d);
        if (iLJJIIJZLJL == i) {
            return i;
        }
        Object obj = c181d.LIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, iLJJIIJZLJL, i);
        this.g = objArr;
        this.h = size() - (i - iLJJIIJZLJL);
        return iLJJIIJZLJL;
    }

    public final Object[] LJIJ(int i, int i2, Object[] objArr) {
        if (i2 >= 0) {
            if (i2 == 0) {
                return objArr;
            }
            int i3 = (i >> i2) & 31;
            Object obj = objArr[i3];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            Object objLJIJ = LJIJ(i, i2 - 5, (Object[]) obj);
            if (i3 < 31) {
                int i4 = i3 + 1;
                if (objArr[i4] != null) {
                    if (LJIIJ(objArr)) {
                        ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, i4, 32);
                    }
                    Object[] objArrLJIILLIIL = LJIILLIIL();
                    ArraysKt.copyInto(objArr, objArrLJIILLIIL, 0, 0, i4);
                    objArr = objArrLJIILLIIL;
                }
            }
            if (objLJIJ != objArr[i3]) {
                Object[] objArrLJIIL = LJIIL(objArr);
                objArrLJIIL[i3] = objLJIJ;
                return objArrLJIIL;
            }
            return objArr;
        }
        "shift should be positive".toString();
        throw new IllegalArgumentException("shift should be positive");
    }

    public final void LJIJJLI(int i, int i2, Object[] objArr) {
        if (i2 == 0) {
            this.f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.g = objArr;
            this.h = i;
            this.d = i2;
            return;
        }
        C181D c181d = new C181D(null);
        Intrinsics.checkNotNull(objArr);
        Object[] objArrLJIJI = LJIJI(objArr, i2, i, c181d);
        Intrinsics.checkNotNull(objArrLJIJI);
        Object obj = c181d.LIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.g = (Object[]) obj;
        this.h = i;
        if (objArrLJIJI[1] == null) {
            this.f = (Object[]) objArrLJIJI[0];
            this.d = i2 - 5;
        } else {
            this.f = objArrLJIJI;
            this.d = i2;
        }
    }

    public final void LJJIFFI(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i = this.d;
        if (size > (1 << i)) {
            this.f = LJJII(LJIIZILJ(objArr), objArr2, this.d + 5);
            this.g = objArr3;
            this.d += 5;
            this.h = size() + 1;
            return;
        }
        if (objArr == null) {
            this.f = objArr2;
            this.g = objArr3;
            this.h = size() + 1;
        } else {
            this.f = LJJII(objArr, objArr2, i);
            this.g = objArr3;
            this.h = size() + 1;
        }
    }

    public PersistentVectorBuilder(InterfaceC394220FQz<? extends E> interfaceC394220FQz, Object[] objArr, Object[] objArr2, int i) {
        this.a = interfaceC394220FQz;
        this.b = objArr;
        this.c = objArr2;
        this.d = i;
        this.f = objArr;
        this.g = objArr2;
        this.h = interfaceC394220FQz.size();
    }

    public final Object[] LJIJI(Object[] objArr, int i, int i2, C181D c181d) {
        Object[] objArrLJIJI;
        int i3 = ((i2 - 1) >> i) & 31;
        if (i == 5) {
            c181d.LIZ = objArr[i3];
            objArrLJIJI = null;
        } else {
            Object obj = objArr[i3];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrLJIJI = LJIJI((Object[]) obj, i - 5, i2, c181d);
            if (objArrLJIJI == null) {
            }
            Object[] objArrLJIIL = LJIIL(objArr);
            objArrLJIIL[i3] = objArrLJIJI;
            return objArrLJIIL;
        }
        if (i3 == 0) {
            return null;
        }
        Object[] objArrLJIIL2 = LJIIL(objArr);
        objArrLJIIL2[i3] = objArrLJIJI;
        return objArrLJIIL2;
    }

    public final int LJJIIJZLJL(Function1<? super E, Boolean> function1, Object[] objArr, int i, C181D c181d) {
        Object[] objArrLJIIL = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (function1.invoke(obj).booleanValue()) {
                if (!z) {
                    objArrLJIIL = LJIIL(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrLJIIL[i2] = obj;
                i2++;
            }
        }
        c181d.LIZ = objArrLJIIL;
        return i2;
    }

    public final Object LJJIJIIJI(int i, int i2, int i3, Object[] objArr) {
        int size = size() - i;
        if (size == 1) {
            Object obj = this.g[0];
            LJIJJLI(i, i2, objArr);
            return obj;
        }
        Object[] objArr2 = this.g;
        Object obj2 = objArr2[i3];
        Object[] objArrLJIIL = LJIIL(objArr2);
        ArraysKt.copyInto(objArr2, objArrLJIIL, i3, i3 + 1, size);
        objArrLJIIL[size - 1] = null;
        this.f = objArr;
        this.g = objArrLJIIL;
        this.h = (i + size) - 1;
        this.d = i2;
        return obj2;
    }

    public final Object[] LJIL(Object[] objArr, int i, int i2, Iterator<Object[]> it) {
        if (it.hasNext()) {
            if (i2 >= 0) {
                if (i2 == 0) {
                    return it.next();
                }
                Object[] objArrLJIIL = LJIIL(objArr);
                int i3 = (i >> i2) & 31;
                int i4 = i2 - 5;
                objArrLJIIL[i3] = LJIL((Object[]) objArrLJIIL[i3], i, i4, it);
                while (true) {
                    i3++;
                    if (i3 >= 32 || !it.hasNext()) {
                        break;
                    }
                    objArrLJIIL[i3] = LJIL((Object[]) objArrLJIIL[i3], 0, i4, it);
                }
                return objArrLJIIL;
            }
            "negative shift".toString();
            throw new IllegalArgumentException("negative shift");
        }
        "invalid buffersIterator".toString();
        throw new IllegalArgumentException("invalid buffersIterator");
    }

    public final Object[] LJJIJ(Object[] objArr, int i, int i2, C181D c181d) {
        int iLJJIJIIJIL = 31;
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            Object obj = objArr[i3];
            Object[] objArrLJIIL = LJIIL(objArr);
            ArraysKt.copyInto(objArr, objArrLJIIL, i3, i3 + 1, 32);
            objArrLJIIL[31] = c181d.LIZ;
            c181d.LIZ = obj;
            return objArrLJIIL;
        }
        if (objArr[31] == null) {
            iLJJIJIIJIL = 31 & ((LJJIJIIJIL() - 1) >> i);
        }
        Object[] objArrLJIIL2 = LJIIL(objArr);
        int i4 = i - 5;
        int i5 = i3 + 1;
        if (i5 <= iLJJIJIIJIL) {
            while (true) {
                Object obj2 = objArrLJIIL2[iLJJIJIIJIL];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrLJIIL2[iLJJIJIIJIL] = LJJIJ((Object[]) obj2, i4, 0, c181d);
                if (iLJJIJIIJIL == i5) {
                    break;
                }
                iLJJIJIIJIL--;
            }
        }
        Object obj3 = objArrLJIIL2[i3];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrLJIIL2[i3] = LJJIJ((Object[]) obj3, i4, i2, c181d);
        return objArrLJIIL2;
    }

    public final Object[] LJJIJIL(Object[] objArr, int i, int i2, E e, C181D c181d) {
        int i3 = (i2 >> i) & 31;
        Object[] objArrLJIIL = LJIIL(objArr);
        if (i == 0) {
            if (objArrLJIIL != objArr) {
                ((AbstractList) this).modCount++;
            }
            c181d.LIZ = objArrLJIIL[i3];
            objArrLJIIL[i3] = e;
            return objArrLJIIL;
        }
        Object obj = objArrLJIIL[i3];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrLJIIL[i3] = LJJIJIL((Object[]) obj, i - 5, i2, e, c181d);
        return objArrLJIIL;
    }

    public final Object[] LJIIIIZZ(Object[] objArr, int i, int i2, Object obj, C181D c181d) {
        Object obj2;
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            c181d.LIZ = objArr[31];
            Object[] objArrLJIIL = LJIIL(objArr);
            ArraysKt.copyInto(objArr, objArrLJIIL, i3 + 1, i3, 31);
            objArrLJIIL[i3] = obj;
            return objArrLJIIL;
        }
        Object[] objArrLJIIL2 = LJIIL(objArr);
        int i4 = i - 5;
        Object obj3 = objArrLJIIL2[i3];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrLJIIL2[i3] = LJIIIIZZ((Object[]) obj3, i4, i2, obj, c181d);
        while (true) {
            i3++;
            if (i3 >= 32 || (obj2 = objArrLJIIL2[i3]) == null) {
                break;
            }
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrLJIIL2[i3] = LJIIIIZZ((Object[]) obj2, i4, 0, c181d.LIZ, c181d);
        }
        return objArrLJIIL2;
    }

    public final void LJI(Collection<? extends E> collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        Object[] objArr3 = objArr2;
        if (this.f != null) {
            int i4 = i >> 5;
            C181H c181hLJIIJJI = LJIIJJI(LJJIJIIJIL() >> 5);
            int i5 = i3;
            Object[] objArrLJIILJJIL = objArr3;
            while (c181hLJIIJJI.a - 1 != i4) {
                Object[] objArr4 = (Object[]) c181hLJIIJJI.previous();
                ArraysKt.copyInto(objArr4, objArrLJIILJJIL, 0, 32 - i2, 32);
                objArrLJIILJJIL = LJIILJJIL(i2, objArr4);
                i5--;
                objArr[i5] = objArrLJIILJJIL;
            }
            Object[] objArr5 = (Object[]) c181hLJIIJJI.previous();
            int iLJJIJIIJIL = i3 - (((LJJIJIIJIL() >> 5) - 1) - i4);
            if (iLJJIJIIJIL < i3) {
                objArr3 = objArr[iLJJIJIIJIL];
                Intrinsics.checkNotNull(objArr3);
            }
            LJJIJL(collection, i, objArr5, 32, objArr, iLJJIJIIJIL, objArr3);
            return;
        }
        "root is null".toString();
        throw new IllegalStateException("root is null");
    }

    public final int LJJIII(Function1<? super E, Boolean> function1, Object[] objArr, int i, int i2, C181D c181d, List<Object[]> list, List<Object[]> list2) {
        if (LJIIJ(objArr)) {
            ((ArrayList) list).add(objArr);
        }
        Object obj = c181d.LIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrLJIILLIIL = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!function1.invoke(obj2).booleanValue()) {
                if (i2 == 32) {
                    if (!list.isEmpty()) {
                        objArrLJIILLIIL = (Object[]) ((ArrayList) list).remove(r1.size() - 1);
                    } else {
                        objArrLJIILLIIL = LJIILLIIL();
                    }
                    i2 = 0;
                }
                objArrLJIILLIIL[i2] = obj2;
                i2++;
            }
        }
        c181d.LIZ = objArrLJIILLIIL;
        if (objArr2 != objArrLJIILLIIL) {
            ((ArrayList) list2).add(objArr2);
        }
        return i2;
    }

    public final void LJJIJL(Collection<? extends E> collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrLJIILLIIL;
        if (i3 >= 1) {
            Object[] objArrLJIIL = LJIIL(objArr);
            objArr2[0] = objArrLJIIL;
            int i4 = i & 31;
            int size = ((i + collection.size()) - 1) & 31;
            int i5 = (i2 - i4) + size;
            if (i5 < 32) {
                ArraysKt.copyInto(objArrLJIIL, objArr3, size + 1, i4, i2);
            } else {
                int i6 = (i5 - 32) + 1;
                if (i3 == 1) {
                    objArrLJIILLIIL = objArrLJIIL;
                } else {
                    objArrLJIILLIIL = LJIILLIIL();
                    i3--;
                    objArr2[i3] = objArrLJIILLIIL;
                }
                int i7 = i2 - i6;
                ArraysKt.copyInto(objArrLJIIL, objArr3, 0, i7, i2);
                ArraysKt.copyInto(objArrLJIIL, objArrLJIILLIIL, size + 1, i4, i7);
                objArr3 = objArrLJIILLIIL;
            }
            Iterator<? extends E> it = collection.iterator();
            LIZLLL(objArrLJIIL, i4, it);
            for (int i8 = 1; i8 < i3; i8++) {
                Object[] objArrLJIILLIIL2 = LJIILLIIL();
                LIZLLL(objArrLJIILLIIL2, 0, it);
                objArr2[i8] = objArrLJIILLIIL2;
            }
            LIZLLL(objArr3, 0, it);
            return;
        }
        "requires at least one nullBuffer".toString();
        throw new IllegalArgumentException("requires at least one nullBuffer");
    }
}
