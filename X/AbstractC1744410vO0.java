package X;

/* renamed from: X.0vO0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1744410vO0<T> {
    public T LIZ;

    public abstract T LIZ();

    public final T LIZIZ() {
        T t2;
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = LIZ();
            }
            t2 = this.LIZ;
        }
        return t2;
    }
}
