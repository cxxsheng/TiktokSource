package X;

/* renamed from: X.1HmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2371871HmI<T> {
    public volatile boolean LIZ = false;
    public volatile T LIZIZ;

    public T LIZIZ() {
        throw null;
    }

    public final T LIZ() {
        T t2;
        if (this.LIZIZ != null) {
            return this.LIZIZ;
        }
        if (this.LIZ) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (!this.LIZ) {
                this.LIZIZ = LIZIZ();
                this.LIZ = true;
            }
            t2 = this.LIZIZ;
        }
        return t2;
    }
}
