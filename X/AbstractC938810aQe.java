package X;

/* renamed from: X.0aQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC938810aQe<T> {
    public volatile T LIZ;

    public abstract T LIZ();

    public final T LIZIZ() {
        if (this.LIZ == null) {
            synchronized (this) {
                if (this.LIZ == null) {
                    this.LIZ = LIZ();
                }
            }
        }
        return this.LIZ;
    }
}
