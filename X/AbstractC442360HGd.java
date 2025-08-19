package X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0HGd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC442360HGd<T> {
    public volatile T LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public abstract T LIZ(Object... objArr);

    public final T LIZIZ(Object... objArr) {
        if (!this.LIZIZ.get() && this.LIZ == null) {
            synchronized (this) {
                if (!this.LIZIZ.get() && this.LIZ == null) {
                    this.LIZ = LIZ(objArr);
                    this.LIZIZ.set(true);
                }
            }
        }
        return this.LIZ;
    }
}
