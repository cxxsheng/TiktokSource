package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lpb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559120Lpb<T> {
    public final int LIZ;
    public final Function1<Integer, T> LIZIZ;
    public final T[] LIZJ;

    public C559120Lpb(Function1 initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.LIZ = 10;
        this.LIZIZ = initializer;
        this.LIZJ = (T[]) new Object[10];
    }

    public final T LIZ(int i) {
        if (i < 0) {
            return null;
        }
        int i2 = i % this.LIZ;
        T tInvoke = this.LIZJ[i2];
        if (tInvoke == null) {
            tInvoke = this.LIZIZ.invoke(Integer.valueOf(i2));
            this.LIZJ[i2] = tInvoke;
        }
        Intrinsics.checkNotNull(tInvoke);
        return tInvoke;
    }
}
