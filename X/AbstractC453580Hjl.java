package X;

/* renamed from: X.0Hjl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC453580Hjl<T> {
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public volatile T LIZJ;

    public abstract T LIZIZ();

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
}
