package X;

/* renamed from: X.0il0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1258950il0<T> {
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public volatile T LIZJ;

    public T LIZIZ() {
        throw null;
    }

    public final T LIZ() {
        if (this.LIZJ == null && !this.LIZ) {
            if (this.LIZIZ) {
                return this.LIZJ;
            }
            synchronized (this) {
                if (this.LIZIZ) {
                    return this.LIZJ;
                }
                this.LIZJ = LIZIZ();
                this.LIZIZ = true;
                return this.LIZJ;
            }
        }
        return this.LIZJ;
    }

    public final void LIZJ(T t2) {
        this.LIZJ = t2;
        this.LIZ = true;
    }
}
