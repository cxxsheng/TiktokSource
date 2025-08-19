package X;

/* renamed from: X.0pYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1520360pYd<T> {
    public volatile boolean LIZ;
    public T LIZIZ;

    public abstract T LIZIZ();

    public final T LIZ() {
        T t2 = this.LIZIZ;
        if (t2 == null) {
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
        return t2;
    }
}
