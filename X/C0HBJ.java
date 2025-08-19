package X;

/* renamed from: X.0HBJ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0HBJ<T> {
    public volatile T mInstance;

    public abstract T create(Object... objArr);

    public final void resetInstance() {
        this.mInstance = null;
    }

    public final T get(Object... objArr) {
        if (this.mInstance == null) {
            synchronized (this) {
                if (this.mInstance == null) {
                    this.mInstance = create(objArr);
                }
            }
        }
        return this.mInstance;
    }
}
