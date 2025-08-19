package X;

/* renamed from: X.1HB3, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HB3<E> extends C1HBA<E> {
    public final long LJII() {
        return C2357711HAw.LIZ.getLongVolatile(this, C1HBB.h);
    }

    public final long LJIIIIZZ() {
        return C2357711HAw.LIZ.getLongVolatile(this, C1HB8.g);
    }

    public final void LJIIIZ() {
        C2357711HAw.LIZ.putOrderedLong(this, C1HBB.h, 1L);
    }

    public final void LJIIJ() {
        C2357711HAw.LIZ.putOrderedLong(this, C1HB8.g, 1L);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        if (LJIIIIZZ() == LJII()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Queue
    public final E peek() {
        return (E) C1HB2.LIZLLL(this.b, LIZ());
    }

    @Override // java.util.Queue, X.C1HBI
    public final E poll() {
        long jLIZ = LIZ();
        E[] eArr = this.b;
        E e = (E) C1HB2.LIZLLL(eArr, jLIZ);
        if (e == null) {
            return null;
        }
        C1HB2.LJ(eArr, jLIZ, null);
        LJIIIZ();
        return e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        long jLJII = LJII();
        while (true) {
            long jLJIIIIZZ = LJIIIIZZ();
            long jLJII2 = LJII();
            if (jLJII == jLJII2) {
                return (int) (jLJIIIIZZ - jLJII2);
            }
            jLJII = jLJII2;
        }
    }

    public C1HB3(final int i) {
        new C1HBB<E>(i) { // from class: X.1HBA
        };
    }

    @Override // java.util.Queue
    public final boolean offer(E e) {
        if (e != null) {
            E[] eArr = this.b;
            long jLIZ = LIZ();
            if (C1HB2.LIZLLL(eArr, jLIZ) != null) {
                return false;
            }
            C1HB2.LJ(eArr, jLIZ, e);
            LJIIJ();
            return true;
        }
        throw new NullPointerException("null elements not allowed");
    }
}
