package X;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GY2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GY2<T> {
    public final Lazy LIZ;

    public C0GY2(Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.LIZ = LazyKt__LazyJVMKt.lazy(initializer);
    }
}
