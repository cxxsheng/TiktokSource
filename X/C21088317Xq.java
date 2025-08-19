package X;

import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Xq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21088317Xq implements Predicate {
    public final /* synthetic */ Function1 a;

    public C21088317Xq(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // io.reactivex.functions.Predicate
    public final /* synthetic */ boolean test(Object obj) {
        return ((Boolean) this.a.invoke(obj)).booleanValue();
    }
}
