package X;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: X.0sWS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634330sWS<E> extends AbstractC1634340sWT<E> {
    public static final Integer g = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    public final AtomicLong c;
    public long d;
    public final AtomicLong e;
    public final int f;

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        if (this.c.get() == this.e.get()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Queue
    public final E peek() {
        return this.a.get(((int) this.e.get()) & this.b);
    }

    @Override // java.util.Queue
    public final E poll() {
        long j = this.e.get();
        int i = ((int) j) & this.b;
        AtomicReferenceArray<E> atomicReferenceArray = this.a;
        E e = atomicReferenceArray.get(i);
        if (e == null) {
            return null;
        }
        atomicReferenceArray.lazySet(i, null);
        this.e.lazySet(j + 1);
        return e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        long j = this.e.get();
        while (true) {
            long j2 = this.c.get();
            long j3 = this.e.get();
            if (j == j3) {
                return (int) (j2 - j3);
            }
            j = j3;
        }
    }

    public C1634330sWS(int i) {
        super(i);
        this.c = new AtomicLong();
        this.e = new AtomicLong();
        this.f = Math.min(i / 4, g.intValue());
    }

    @Override // java.util.Queue
    public final boolean offer(E e) {
        if (e != null) {
            AtomicReferenceArray<E> atomicReferenceArray = this.a;
            int i = this.b;
            long j = this.c.get();
            int i2 = ((int) j) & i;
            if (j >= this.d) {
                long j2 = this.f + j;
                if (atomicReferenceArray.get(i & ((int) j2)) == null) {
                    this.d = j2;
                } else if (atomicReferenceArray.get(i2) != null) {
                    return false;
                }
            }
            atomicReferenceArray.lazySet(i2, e);
            this.c.lazySet(j + 1);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }
}
