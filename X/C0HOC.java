package X;

/* renamed from: X.0HOC, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0HOC<T> {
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
