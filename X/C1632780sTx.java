package X;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: X.0sTx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632780sTx<T> implements InterfaceC1632270sT8<T> {
    public static final int i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public static final Object j = new Object();
    public final AtomicLong a;
    public int b;
    public long c;
    public final int d;
    public AtomicReferenceArray<Object> e;
    public final int f;
    public AtomicReferenceArray<Object> g;
    public final AtomicLong h;

    @Override // X.InterfaceC1630070sPa
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // X.InterfaceC1630070sPa
    public final boolean isEmpty() {
        if (this.a.get() == this.h.get()) {
            return true;
        }
        return false;
    }

    public final T LIZIZ() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.g;
        long j2 = this.h.get();
        int i2 = this.f;
        int i3 = ((int) j2) & i2;
        T t2 = (T) atomicReferenceArray.get(i3);
        if (t2 == j) {
            int i4 = i2 + 1;
            AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i4);
            atomicReferenceArray.lazySet(i4, null);
            this.g = atomicReferenceArray2;
            return (T) atomicReferenceArray2.get(i3);
        }
        return t2;
    }

    @Override // X.InterfaceC1632270sT8, X.InterfaceC1630070sPa
    public final T poll() {
        boolean z;
        AtomicReferenceArray<Object> atomicReferenceArray = this.g;
        long j2 = this.h.get();
        int i2 = this.f;
        int i3 = ((int) j2) & i2;
        T t2 = (T) atomicReferenceArray.get(i3);
        if (t2 == j) {
            z = true;
        } else {
            z = false;
        }
        if (t2 != null) {
            if (!z) {
                atomicReferenceArray.lazySet(i3, null);
                this.h.lazySet(j2 + 1);
                return t2;
            }
        } else if (!z) {
            return null;
        }
        int i4 = i2 + 1;
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i4);
        atomicReferenceArray.lazySet(i4, null);
        this.g = atomicReferenceArray2;
        T t3 = (T) atomicReferenceArray2.get(i3);
        if (t3 != null) {
            atomicReferenceArray2.lazySet(i3, null);
            this.h.lazySet(j2 + 1);
        }
        return t3;
    }

    public C1632780sTx(int i2) {
        AtomicLong atomicLong = new AtomicLong();
        this.a = atomicLong;
        this.h = new AtomicLong();
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i2) - 1));
        int i3 = iNumberOfLeadingZeros - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iNumberOfLeadingZeros + 1);
        this.e = atomicReferenceArray;
        this.d = i3;
        this.b = Math.min(iNumberOfLeadingZeros / 4, i);
        this.g = atomicReferenceArray;
        this.f = i3;
        this.c = i3 - 1;
        atomicLong.lazySet(0L);
    }

    @Override // X.InterfaceC1630070sPa
    public final boolean offer(T t2) {
        if (t2 != null) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.e;
            long j2 = this.a.get();
            int i2 = this.d;
            int i3 = ((int) j2) & i2;
            if (j2 < this.c) {
                atomicReferenceArray.lazySet(i3, t2);
                this.a.lazySet(j2 + 1);
                return true;
            }
            long j3 = this.b + j2;
            if (atomicReferenceArray.get(((int) j3) & i2) == null) {
                this.c = j3 - 1;
                atomicReferenceArray.lazySet(i3, t2);
                this.a.lazySet(j2 + 1);
                return true;
            }
            long j4 = j2 + 1;
            if (atomicReferenceArray.get(((int) j4) & i2) == null) {
                atomicReferenceArray.lazySet(i3, t2);
                this.a.lazySet(j4);
                return true;
            }
            long j5 = i2;
            AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
            this.e = atomicReferenceArray2;
            this.c = (j5 + j2) - 1;
            atomicReferenceArray2.lazySet(i3, t2);
            atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
            atomicReferenceArray.lazySet(i3, j);
            this.a.lazySet(j4);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    public final boolean LIZ(T t2, T t3) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.e;
        long j2 = this.a.get();
        int i2 = this.d;
        long j3 = 2 + j2;
        if (atomicReferenceArray.get(((int) j3) & i2) == null) {
            int i3 = ((int) j2) & i2;
            atomicReferenceArray.lazySet(i3 + 1, t3);
            atomicReferenceArray.lazySet(i3, t2);
            this.a.lazySet(j3);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.e = atomicReferenceArray2;
        int i4 = ((int) j2) & i2;
        atomicReferenceArray2.lazySet(i4 + 1, t3);
        atomicReferenceArray2.lazySet(i4, t2);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i4, j);
        this.a.lazySet(j3);
        return true;
    }
}
