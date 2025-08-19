package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0UkV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC785280UkV<T, R> {
    public boolean LIZ;

    public abstract Function1<R, Unit> LIZ();

    public abstract boolean LIZJ(T t2);

    public abstract R LIZLLL(T t2);

    public void LIZIZ(T t2) {
        Function1<R, Unit> function1LIZ;
        boolean zLIZJ = LIZJ(t2);
        if (zLIZJ != this.LIZ) {
            this.LIZ = zLIZJ;
        }
        if (this.LIZ && (function1LIZ = LIZ()) != null) {
            function1LIZ.invoke(LIZLLL(t2));
        }
    }
}
