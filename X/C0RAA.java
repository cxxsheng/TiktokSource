package X;

import io.reactivex.functions.BiFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RAA, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RAA implements BiFunction {
    public final /* synthetic */ Function2 LIZ;

    public C0RAA(Function2 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = function;
    }

    @Override // io.reactivex.functions.BiFunction
    public final /* synthetic */ Object apply(Object obj, Object obj2) {
        return this.LIZ.invoke(obj, obj2);
    }
}
