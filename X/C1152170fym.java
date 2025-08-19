package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1152170fym<T, A> {
    public Function1<? super A, ? extends T> LIZ;
    public volatile T LIZIZ;

    public C1152170fym(Function1<? super A, ? extends T> creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = creator;
    }

    public final T LIZ(A a) {
        T tInvoke;
        T t2 = this.LIZIZ;
        if (t2 != null) {
            return t2;
        }
        synchronized (this) {
            tInvoke = this.LIZIZ;
            if (tInvoke == null) {
                Function1<? super A, ? extends T> function1 = this.LIZ;
                Intrinsics.checkNotNull(function1);
                tInvoke = function1.invoke(a);
                this.LIZIZ = tInvoke;
                this.LIZ = null;
            }
        }
        return tInvoke;
    }
}
