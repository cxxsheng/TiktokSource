package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02KY, reason: invalid class name */
/* loaded from: classes.dex */
public class C02KY<R, T> {
    public volatile T LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;

    public T LIZIZ() {
        throw null;
    }

    public final Object LIZ() {
        if (this.LIZ != null) {
            T t2 = this.LIZ;
            if (t2 == null) {
                Intrinsics.throwNpe();
            }
            return t2;
        }
        if (!this.LIZJ && !this.LIZIZ) {
            synchronized (this) {
                if (this.LIZJ) {
                    return this.LIZ;
                }
                this.LIZ = LIZIZ();
                this.LIZJ = true;
                return this.LIZ;
            }
        }
        return this.LIZ;
    }
}
