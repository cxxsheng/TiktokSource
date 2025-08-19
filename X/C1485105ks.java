package X;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1485105ks implements Function {
    public final /* synthetic */ Function1 a;

    public C1485105ks(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ Object apply(Object obj) {
        return this.a.invoke(obj);
    }
}
