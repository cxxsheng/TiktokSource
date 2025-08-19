package X;

/* renamed from: X.0Q9R, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q9R<T> {
    public T LIZ;
    public long LIZIZ;
    public final int LIZJ;

    public C0Q9R(int i) {
        this.LIZJ = i;
    }

    public final void LIZIZ(T t2) {
        this.LIZ = t2;
        this.LIZIZ = System.currentTimeMillis();
    }

    public final T LIZ(T t2) {
        if (this.LIZIZ == 0) {
            return this.LIZ;
        }
        if (this.LIZJ > 0 && System.currentTimeMillis() - this.LIZIZ > this.LIZJ) {
            return t2;
        }
        return this.LIZ;
    }
}
