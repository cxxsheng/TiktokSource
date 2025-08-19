package X;

/* renamed from: X.0IC1, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0IC1<T> {
    public volatile T LIZ;

    public abstract T LIZIZ();

    public final T LIZ() {
        if (this.LIZ != null) {
            return this.LIZ;
        }
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ != null) {
                return this.LIZ;
            }
            this.LIZ = LIZIZ();
            return this.LIZ;
        }
    }
}
