package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5R, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5R {
    public static final C0G5F LIZ(Function0 onLoading, Function1 onError, Function2 onSuccess) {
        Intrinsics.checkNotNullParameter(onLoading, "onLoading");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        return new C0G5F(onLoading, onError, onSuccess);
    }
}
