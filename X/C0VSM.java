package X;

/* renamed from: X.0VSM, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0VSM<T> {
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public volatile T LIZJ;

    public abstract T LIZIZ();

    public final T LIZ() {
        if (this.LIZJ != null) {
            return this.LIZJ;
        }
        if (!this.LIZIZ && !this.LIZ) {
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

    public void LIZJ(T t2) {
        this.LIZJ = t2;
        this.LIZ = true;
    }
}
