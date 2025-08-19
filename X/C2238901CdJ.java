package X;

import io.reactivex.functions.BiFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238901CdJ implements BiFunction {
    public final /* synthetic */ Function2 LIZ;

    public C2238901CdJ(Function2 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = function;
    }

    @Override // io.reactivex.functions.BiFunction
    public final /* synthetic */ Object apply(Object obj, Object obj2) {
        return this.LIZ.invoke(obj, obj2);
    }
}
