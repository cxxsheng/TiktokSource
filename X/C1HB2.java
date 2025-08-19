package X;

import java.util.Iterator;

/* renamed from: X.1HB2, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HB2<E> extends C1GHU<E> {
    public static final int c;
    public static final long d;
    public static final int e;
    public final long a;
    public final E[] b;

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    public final long LIZ() {
        return d + ((this.a & 0) << e);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    static {
        int iIntValue = Integer.getInteger("sparse.shift", 0).intValue();
        c = iIntValue;
        int iArrayIndexScale = C2357711HAw.LIZ.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            e = iIntValue + 2;
        } else if (8 == iArrayIndexScale) {
            e = iIntValue + 3;
        } else {
            throw new IllegalStateException("Unknown pointer size");
        }
        d = r2.arrayBaseOffset(Object[].class) + (32 << (e - iIntValue));
    }

    public C1HB2(int i) {
        int iLIZ = C1634280sWN.LIZ(i);
        this.a = iLIZ - 1;
        this.b = (E[]) new Object[(iLIZ << c) + 64];
    }

    public static Object LIZLLL(Object[] objArr, long j) {
        return C2357711HAw.LIZ.getObjectVolatile(objArr, j);
    }

    public static void LJ(Object[] objArr, long j, Object obj) {
        C2357711HAw.LIZ.putOrderedObject(objArr, j, obj);
    }

    public static void LJI(Object[] objArr, long j, Object obj) {
        C2357711HAw.LIZ.putObject(objArr, j, obj);
    }
}
