package X;

/* renamed from: X.0zDb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1891720zDb<T> {
    public volatile boolean LIZ;
    public volatile T LIZIZ;

    public T LIZIZ() {
        throw null;
    }

    public final T LIZ() {
        if (this.LIZIZ != null) {
            return this.LIZIZ;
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
