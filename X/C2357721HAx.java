package X;

import java.util.Iterator;
import sun.misc.Unsafe;

/* renamed from: X.1HAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357721HAx<E> extends C1HB0<E> {
    public static final long j;
    public static final long k;
    public static final long l;

    /* renamed from: m, reason: collision with root package name */
    public static final int f4964m;
    public static final int i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public static final Object n = new Object();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    public final long LIZLLL() {
        return C2357711HAw.LIZ.getLongVolatile(this, k);
    }

    public final long LJI() {
        return C2357711HAw.LIZ.getLongVolatile(this, j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        long jLIZLLL = LIZLLL();
        while (true) {
            long jLJI = LJI();
            long jLIZLLL2 = LIZLLL();
            if (jLIZLLL == jLIZLLL2) {
                return (int) (jLJI - jLIZLLL2);
            }
            jLIZLLL = jLIZLLL2;
        }
    }

    @Override // java.util.Queue
    public final E peek() {
        E[] eArr = this.g;
        long j2 = this.h & this.f;
        E e = (E) LJ(eArr, LIZ(j2));
        if (e == n) {
            E[] eArr2 = (E[]) ((Object[]) LJ(eArr, LIZ(eArr.length - 1)));
            this.g = eArr2;
            return (E) LJ(eArr2, LIZ(j2));
        }
        return e;
    }

    static {
        Unsafe unsafe = C2357711HAw.LIZ;
        int iArrayIndexScale = unsafe.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            f4964m = 2;
        } else if (8 == iArrayIndexScale) {
            f4964m = 3;
        } else {
            throw new IllegalStateException("Unknown pointer size");
        }
        l = unsafe.arrayBaseOffset(Object[].class);
        try {
            j = unsafe.objectFieldOffset(C1GHT.class.getDeclaredField("a"));
            try {
                k = unsafe.objectFieldOffset(C1HB0.class.getDeclaredField("h"));
            } catch (NoSuchFieldException e) {
                InternalError internalError = new InternalError();
                internalError.initCause(e);
                throw internalError;
            }
        } catch (NoSuchFieldException e2) {
            InternalError internalError2 = new InternalError();
            internalError2.initCause(e2);
            throw internalError2;
        }
    }

    @Override // java.util.Queue
    public final E poll() {
        boolean z;
        E[] eArr = this.g;
        long j2 = this.h;
        long j3 = this.f & j2;
        long jLIZ = LIZ(j3);
        E e = (E) LJ(eArr, jLIZ);
        if (e == n) {
            z = true;
        } else {
            z = false;
        }
        if (e != null) {
            if (!z) {
                LJIIIIZZ(eArr, jLIZ, null);
                LJII(j2 + 1);
                return e;
            }
        } else {
            if (z) {
            }
            return null;
        }
        E[] eArr2 = (E[]) ((Object[]) LJ(eArr, LIZ(eArr.length - 1)));
        this.g = eArr2;
        long jLIZ2 = LIZ(j3);
        E e2 = (E) LJ(eArr2, jLIZ2);
        if (e2 != null) {
            LJIIIIZZ(eArr2, jLIZ2, null);
            LJII(j2 + 1);
            return e2;
        }
        return null;
    }

    public static long LIZ(long j2) {
        return l + (j2 << f4964m);
    }

    public final void LJII(long j2) {
        C2357711HAw.LIZ.putOrderedLong(this, k, j2);
    }

    public final void LJIIIZ(long j2) {
        C2357711HAw.LIZ.putOrderedLong(this, j, j2);
    }

    public C2357721HAx(int i2) {
        int iLIZ = C1634280sWN.LIZ(i2);
        long j2 = iLIZ - 1;
        E[] eArr = (E[]) new Object[iLIZ + 1];
        this.e = eArr;
        this.d = j2;
        this.b = Math.min(iLIZ / 4, i);
        this.g = eArr;
        this.f = j2;
        this.c = j2 - 1;
        LJIIIZ(0L);
    }

    @Override // java.util.Queue
    public final boolean offer(E e) {
        if (e != null) {
            E[] eArr = this.e;
            long j2 = this.a;
            long j3 = this.d;
            long jLIZ = LIZ(j2 & j3);
            if (j2 < this.c) {
                LJIIIIZZ(eArr, jLIZ, e);
                LJIIIZ(j2 + 1);
                return true;
            }
            long j4 = this.b + j2;
            if (LJ(eArr, LIZ(j4 & j3)) == null) {
                this.c = j4 - 1;
                LJIIIIZZ(eArr, jLIZ, e);
                LJIIIZ(j2 + 1);
                return true;
            }
            long j5 = j2 + 1;
            if (LJ(eArr, LIZ(j5 & j3)) != null) {
                LJIIIIZZ(eArr, jLIZ, e);
                LJIIIZ(j5);
                return true;
            }
            E[] eArr2 = (E[]) new Object[eArr.length];
            this.e = eArr2;
            this.c = (j3 + j2) - 1;
            LJIIIIZZ(eArr2, jLIZ, e);
            LJIIIIZZ(eArr, LIZ(eArr.length - 1), eArr2);
            LJIIIIZZ(eArr, jLIZ, n);
            LJIIIZ(j5);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    public static <E> Object LJ(E[] eArr, long j2) {
        return C2357711HAw.LIZ.getObjectVolatile(eArr, j2);
    }

    public static void LJIIIIZZ(Object[] objArr, long j2, Object obj) {
        C2357711HAw.LIZ.putOrderedObject(objArr, j2, obj);
    }
}
