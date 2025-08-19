package X;

import androidx.arch.core.util.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tJ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664490tJ6 implements Function {
    public final /* synthetic */ Function1 LIZ;

    public C1664490tJ6(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = function;
    }

    @Override // androidx.arch.core.util.Function
    public final /* synthetic */ Object apply(Object obj) {
        return this.LIZ.invoke(obj);
    }
}
