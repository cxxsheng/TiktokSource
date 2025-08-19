package X;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gdh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424340Gdh<T> {
    public final Lazy LIZ;

    public C424340Gdh(Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.LIZ = LazyKt__LazyJVMKt.lazy(initializer);
    }
}
