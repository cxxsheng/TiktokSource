package X;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1630110sPe<T, U> {
    public Pair<? extends T, ? extends U> LIZ;

    public final U LJ(T t2, Function1<? super T, ? extends U> transformer) {
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Pair<? extends T, ? extends U> pair = this.LIZ;
        if (pair != null && pair.getFirst() == t2) {
            return pair.getSecond();
        }
        U uInvoke = transformer.invoke(t2);
        this.LIZ = TuplesKt.to(t2, uInvoke);
        return uInvoke;
    }
}
