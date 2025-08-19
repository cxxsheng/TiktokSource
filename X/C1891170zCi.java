package X;

import android.util.SparseArray;
import java.util.LinkedList;

/* renamed from: X.0zCi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891170zCi<T> {
    public final SparseArray<C1891180zCj<T>> LIZ = new SparseArray<>();
    public C1891180zCj<T> LIZIZ;
    public C1891180zCj<T> LIZJ;

    public synchronized T removeFromEnd() {
        C1891180zCj<T> c1891180zCj = this.LIZJ;
        if (c1891180zCj == null) {
            return null;
        }
        T tPollLast = c1891180zCj.LIZJ.pollLast();
        if (c1891180zCj.LIZJ.isEmpty()) {
            LIZ(c1891180zCj);
            this.LIZ.remove(c1891180zCj.LIZIZ);
        }
        return tPollLast;
    }

    public final synchronized void LIZ(C1891180zCj<T> c1891180zCj) {
        C1891180zCj c1891180zCj2 = (C1891180zCj<T>) c1891180zCj.LIZ;
        C1891180zCj c1891180zCj3 = (C1891180zCj<T>) c1891180zCj.LIZLLL;
        if (c1891180zCj2 != null) {
            c1891180zCj2.LIZLLL = c1891180zCj3;
        }
        if (c1891180zCj3 != null) {
            c1891180zCj3.LIZ = c1891180zCj2;
        }
        c1891180zCj.LIZ = null;
        c1891180zCj.LIZLLL = null;
        if (c1891180zCj == this.LIZIZ) {
            this.LIZIZ = c1891180zCj3;
        }
        if (c1891180zCj == this.LIZJ) {
            this.LIZJ = c1891180zCj2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized T acquire(int i) {
        C1891180zCj c1891180zCj = (C1891180zCj<T>) ((C1891180zCj<T>) this.LIZ.get(i));
        if (c1891180zCj == null) {
            return null;
        }
        T t2 = (T) c1891180zCj.LIZJ.pollFirst();
        if (this.LIZIZ != c1891180zCj) {
            LIZ(c1891180zCj);
            C1891180zCj<T> c1891180zCj2 = this.LIZIZ;
            if (c1891180zCj2 == 0) {
                this.LIZIZ = c1891180zCj;
                this.LIZJ = c1891180zCj;
            } else {
                c1891180zCj.LIZLLL = c1891180zCj2;
                c1891180zCj2.LIZ = c1891180zCj;
                this.LIZIZ = c1891180zCj;
            }
        }
        return t2;
    }

    public synchronized void release(int i, T t2) {
        C1891180zCj<T> c1891180zCj = this.LIZ.get(i);
        if (c1891180zCj == null) {
            c1891180zCj = (C1891180zCj<T>) new C1891180zCj(i, new LinkedList());
            this.LIZ.put(i, c1891180zCj);
        }
        c1891180zCj.LIZJ.addLast(t2);
        if (this.LIZIZ != c1891180zCj) {
            LIZ(c1891180zCj);
            C1891180zCj<T> c1891180zCj2 = this.LIZIZ;
            if (c1891180zCj2 == 0) {
                this.LIZIZ = (C1891180zCj<T>) c1891180zCj;
                this.LIZJ = (C1891180zCj<T>) c1891180zCj;
            } else {
                c1891180zCj.LIZLLL = c1891180zCj2;
                c1891180zCj2.LIZ = (C1891180zCj<I>) c1891180zCj;
                this.LIZIZ = (C1891180zCj<T>) c1891180zCj;
            }
        }
    }
}
