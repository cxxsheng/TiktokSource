package X;

import io.reactivex.functions.BiFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final /* synthetic */ class C2187261AcD implements BiFunction {
    public final /* synthetic */ Function2 LIZ;

    public C2187261AcD(Function2 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = function;
    }

    @Override // io.reactivex.functions.BiFunction
    public final /* synthetic */ Object apply(Object obj, Object obj2) {
        return this.LIZ.invoke(obj, obj2);
    }
}
