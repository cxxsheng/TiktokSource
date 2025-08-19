package X;

/* renamed from: X.0H2N, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0H2N<T> {
    public volatile T LIZ;

    public abstract T LIZ(Object... objArr);

    public final T LIZIZ(Object... objArr) {
        if (this.LIZ == null) {
            synchronized (this) {
                if (this.LIZ == null) {
                    this.LIZ = LIZ(objArr);
                }
            }
        }
        return this.LIZ;
    }
}
