package X;

/* renamed from: X.0qJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1549540qJh<T> {
    public volatile boolean LIZ;
    public volatile T LIZIZ;

    public abstract T LIZIZ();

    public final T LIZ() {
        if (this.LIZIZ == null) {
            if (this.LIZ) {
                return this.LIZIZ;
            }
            synchronized (this) {
                if (this.LIZ) {
                    return this.LIZIZ;
                }
                this.LIZIZ = LIZIZ();
                this.LIZ = true;
                return this.LIZIZ;
            }
        }
        return this.LIZIZ;
    }
}
