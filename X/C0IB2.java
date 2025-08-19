package X;

/* renamed from: X.0IB2, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0IB2<T> {
    public volatile C0IE0 LIZ;

    public abstract C0IE0 LIZ(Object... objArr);

    public final T LIZIZ(Object... objArr) {
        if (this.LIZ == null) {
            synchronized (this) {
                if (this.LIZ == null) {
                    this.LIZ = LIZ(objArr);
                }
            }
        }
        return (T) this.LIZ;
    }
}
