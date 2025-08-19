package X;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.181C, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C181C<E> extends AbstractPersistentList<E> {
    public final Object[] a;
    public final Object[] b;
    public final int c;
    public final int d;

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.c;
    }

    @Override // X.InterfaceC394220FQz
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final PersistentVectorBuilder<E> builder() {
        return new PersistentVectorBuilder<>(this, this.a, this.b, this.d);
    }

    public final int LJIIL() {
        return (size() - 1) & (-32);
    }

    @Override // X.InterfaceC394220FQz
    public final InterfaceC394220FQz<E> LJFF(Function1<? super E, Boolean> function1) {
        PersistentVectorBuilder<E> persistentVectorBuilderBuilder = builder();
        persistentVectorBuilderBuilder.LJJIIZI(function1);
        return persistentVectorBuilderBuilder.LIZ();
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final ListIterator<E> listIterator(final int i) {
        AnonymousClass1819.LIZIZ(i, size());
        final Object[] objArr = this.a;
        final Object[] objArr2 = this.b;
        final int size = size();
        final int i2 = (this.d / 5) + 1;
        return new C181H<T>(objArr, objArr2, i, size, i2) { // from class: X.181F
            public final T[] c;
            public final C181G<T> d;

            @Override // java.util.ListIterator, java.util.Iterator
            public final T next() {
                if (hasNext()) {
                    if (this.d.hasNext()) {
                        this.a++;
                        return this.d.next();
                    }
                    T[] tArr = this.c;
                    int i3 = this.a;
                    this.a = i3 + 1;
                    return tArr[i3 - this.d.b];
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator
            public final T previous() {
                if (hasPrevious()) {
                    int i3 = this.a;
                    C181G<T> c181g = this.d;
                    int i4 = c181g.b;
                    if (i3 > i4) {
                        T[] tArr = this.c;
                        int i5 = i3 - 1;
                        this.a = i5;
                        return tArr[i5 - i4];
                    }
                    this.a = i3 - 1;
                    return c181g.previous();
                }
                throw new NoSuchElementException();
            }

            {
                super(i, size);
                this.c = objArr2;
                int i3 = (size - 1) & (-32);
                this.d = new C181G<>(RangesKt___RangesKt.coerceAtMost(i, i3), i3, i2, objArr);
            }
        };
    }

    @Override // X.InterfaceC394220FQz
    public final InterfaceC394220FQz<E> LIZJ(int i) {
        AnonymousClass1819.LIZ(i, size());
        int iLJIIL = LJIIL();
        if (i >= iLJIIL) {
            return LJIIJJI(iLJIIL, this.d, i - iLJIIL, this.a);
        }
        return LJIIJJI(iLJIIL, this.d, 0, LJIIJ(this.a, this.d, i, new C181D(this.b[0])));
    }

    @Override // java.util.Collection, java.util.List, X.InterfaceC394220FQz
    public final InterfaceC394220FQz<E> add(E e) {
        int size = size() - LJIIL();
        if (size < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(this.b, 32);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[size] = e;
            return new C181C(size() + 1, this.d, this.a, objArrCopyOf);
        }
        Object[] objArr = new Object[32];
        objArr[0] = e;
        return LJIIIIZZ(this.a, this.b, objArr);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final E get(int i) {
        Object[] objArr;
        AnonymousClass1819.LIZ(i, size());
        if (LJIIL() <= i) {
            objArr = this.b;
        } else {
            objArr = this.a;
            for (int i2 = this.d; i2 > 0; i2 -= 5) {
                Object obj = objArr[(i >> i2) & 31];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return (E) objArr[i & 31];
    }

    @Override // java.util.List, X.InterfaceC394220FQz
    public final InterfaceC394220FQz<E> add(int i, E e) {
        AnonymousClass1819.LIZIZ(i, size());
        if (i == size()) {
            return add((C181C<E>) e);
        }
        int iLJIIL = LJIIL();
        if (i >= iLJIIL) {
            return LJ(i - iLJIIL, e, this.a);
        }
        C181D c181d = new C181D(null);
        return LJ(0, c181d.LIZ, LIZLLL(this.a, this.d, i, e, c181d));
    }

    @Override // kotlin.collections.AbstractList, java.util.List, X.InterfaceC394220FQz
    public final InterfaceC394220FQz<E> set(int i, E e) {
        AnonymousClass1819.LIZ(i, size());
        if (LJIIL() <= i) {
            Object[] objArrCopyOf = Arrays.copyOf(this.b, 32);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i & 31] = e;
            return new C181C(size(), this.d, this.a, objArrCopyOf);
        }
        return new C181C(size(), this.d, LJIILJJIL(this.a, this.d, i, e), this.b);
    }

    public final C181C<E> LJIIIIZZ(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i = this.d;
        if (size > (1 << i)) {
            Object[] objArr4 = new Object[32];
            objArr4[0] = objArr;
            int i2 = i + 5;
            return new C181C<>(size() + 1, i2, LJIIIZ(objArr4, objArr2, i2), objArr3);
        }
        return new C181C<>(size() + 1, this.d, LJIIIZ(objArr, objArr2, i), objArr3);
    }

    public final Object[] LJIIIZ(Object[] objArr, Object[] objArr2, int i) {
        Object[] objArrCopyOf;
        int size = ((size() - 1) >> i) & 31;
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i == 5) {
            objArrCopyOf[size] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[size] = LJIIIZ((Object[]) objArrCopyOf[size], objArr2, i - 5);
        return objArrCopyOf;
    }

    public final C181C LJ(int i, Object obj, Object[] objArr) {
        int size = size() - LJIIL();
        Object[] objArrCopyOf = Arrays.copyOf(this.b, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        if (size < 32) {
            ArraysKt.copyInto(this.b, objArrCopyOf, i + 1, i, size);
            objArrCopyOf[i] = obj;
            return new C181C(size() + 1, this.d, objArr, objArrCopyOf);
        }
        Object[] objArr2 = this.b;
        Object obj2 = objArr2[31];
        ArraysKt.copyInto(objArr2, objArrCopyOf, i + 1, i, size - 1);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return LJIIIIZZ(objArr, objArrCopyOf, objArr3);
    }

    public C181C(int i, int i2, Object[] objArr, Object[] objArr2) {
        this.a = objArr;
        this.b = objArr2;
        this.c = i;
        this.d = i2;
        if (size() > 32) {
            size();
            size();
            RangesKt___RangesKt.coerceAtMost(objArr2.length, 32);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Trie-based persistent vector should have at least 33 elements, got ");
            sb.append(size());
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
    }

    public static Object[] LJIILJJIL(Object[] objArr, int i, int i2, Object obj) {
        int i3 = (i2 >> i) & 31;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        if (i == 0) {
            objArrCopyOf[i3] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[i3];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[i3] = LJIILJJIL((Object[]) obj2, i - 5, i2, obj);
        return objArrCopyOf;
    }

    public final Object[] LJI(Object[] objArr, int i, int i2, C181D c181d) {
        Object[] objArrLJI;
        int i3 = (i2 >> i) & 31;
        if (i == 5) {
            c181d.LIZ = objArr[i3];
            objArrLJI = null;
        } else {
            Object obj = objArr[i3];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrLJI = LJI((Object[]) obj, i - 5, i2, c181d);
            if (objArrLJI == null) {
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i3] = objArrLJI;
            return objArrCopyOf;
        }
        if (i3 == 0) {
            return null;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        objArrCopyOf2[i3] = objArrLJI;
        return objArrCopyOf2;
    }

    public final Object[] LJIIJ(Object[] objArr, int i, int i2, C181D c181d) {
        Object[] objArrCopyOf;
        int iLJIIL = 31;
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            if (i3 == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            }
            ArraysKt.copyInto(objArr, objArrCopyOf, i3, i3 + 1, 32);
            objArrCopyOf[31] = c181d.LIZ;
            c181d.LIZ = objArr[i3];
            return objArrCopyOf;
        }
        if (objArr[31] == null) {
            iLJIIL = 31 & ((LJIIL() - 1) >> i);
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        int i4 = i - 5;
        int i5 = i3 + 1;
        if (i5 <= iLJIIL) {
            while (true) {
                Object obj = objArrCopyOf2[iLJIIL];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iLJIIL] = LJIIJ((Object[]) obj, i4, 0, c181d);
                if (iLJIIL == i5) {
                    break;
                }
                iLJIIL--;
            }
        }
        Object obj2 = objArrCopyOf2[i3];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[i3] = LJIIJ((Object[]) obj2, i4, i2, c181d);
        return objArrCopyOf2;
    }

    public final AbstractPersistentList LJIIJJI(int i, int i2, int i3, Object[] objArr) {
        int size = size() - i;
        if (size == 1) {
            if (i2 == 0) {
                if (objArr.length == 33) {
                    objArr = Arrays.copyOf(objArr, 32);
                    Intrinsics.checkNotNullExpressionValue(objArr, "copyOf(this, newSize)");
                }
                return new C181B(objArr);
            }
            C181D c181d = new C181D(null);
            Object[] objArrLJI = LJI(objArr, i2, i - 1, c181d);
            Intrinsics.checkNotNull(objArrLJI);
            Object obj = c181d.LIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            Object[] objArr2 = (Object[]) obj;
            if (objArrLJI[1] == null) {
                Object obj2 = objArrLJI[0];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                return new C181C(i, i2 - 5, (Object[]) obj2, objArr2);
            }
            return new C181C(i, i2, objArrLJI, objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.b, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        int i4 = size - 1;
        if (i3 < i4) {
            ArraysKt.copyInto(this.b, objArrCopyOf, i3, i3 + 1, size);
        }
        objArrCopyOf[i4] = null;
        return new C181C((i + size) - 1, i2, objArr, objArrCopyOf);
    }

    public final Object[] LIZLLL(Object[] objArr, int i, int i2, Object obj, C181D c181d) {
        Object[] objArrCopyOf;
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            if (i3 == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            }
            ArraysKt.copyInto(objArr, objArrCopyOf, i3 + 1, i3, 31);
            c181d.LIZ = objArr[31];
            objArrCopyOf[i3] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        int i4 = i - 5;
        Object obj2 = objArr[i3];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[i3] = LIZLLL((Object[]) obj2, i4, i2, obj, c181d);
        while (true) {
            i3++;
            if (i3 >= 32 || objArrCopyOf2[i3] == null) {
                break;
            }
            Object obj3 = objArr[i3];
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[i3] = LIZLLL((Object[]) obj3, i4, 0, c181d.LIZ, c181d);
        }
        return objArrCopyOf2;
    }
}
