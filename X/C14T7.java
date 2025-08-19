package X;

/* renamed from: X.14T7, reason: invalid class name */
/* loaded from: classes37.dex */
public abstract class C14T7<T> {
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
