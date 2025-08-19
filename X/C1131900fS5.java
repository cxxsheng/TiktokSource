package X;

import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fS5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131900fS5 implements Predicate {
    public final /* synthetic */ Function1 a;

    public C1131900fS5(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // io.reactivex.functions.Predicate
    public final /* synthetic */ boolean test(Object obj) {
        return ((Boolean) this.a.invoke(obj)).booleanValue();
    }
}
