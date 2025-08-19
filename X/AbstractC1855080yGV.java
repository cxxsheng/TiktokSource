package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yGV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1855080yGV<T> {
    public volatile long LIZ = C568800MCl.LIZLLL();
    public volatile T LIZIZ;

    public abstract T LIZ();

    public final T LIZIZ() {
        long jLIZLLL = C568800MCl.LIZLLL();
        if (this.LIZIZ == null || jLIZLLL != this.LIZ) {
            synchronized (this) {
                if (this.LIZIZ == null || jLIZLLL != this.LIZ) {
                    this.LIZIZ = LIZ();
                    this.LIZ = jLIZLLL;
                }
            }
        }
        T t2 = this.LIZIZ;
        Intrinsics.checkNotNull(t2);
        return t2;
    }
}
