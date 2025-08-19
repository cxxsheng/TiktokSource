package X;

/* renamed from: X.1HnL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2372521HnL<T> {
    public volatile boolean LIZ;
    public T LIZIZ;

    public T LIZIZ() {
        throw null;
    }

    public final T LIZ() {
        T t2 = this.LIZIZ;
        if (t2 != null) {
            return t2;
        }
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
}
