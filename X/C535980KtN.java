package X;

import io.reactivex.functions.BiFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KtN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535980KtN implements BiFunction {
    public final /* synthetic */ Function2 LIZ;

    public C535980KtN(Function2 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = function;
    }

    @Override // io.reactivex.functions.BiFunction
    public final /* synthetic */ Object apply(Object obj, Object obj2) {
        return this.LIZ.invoke(obj, obj2);
    }
}
