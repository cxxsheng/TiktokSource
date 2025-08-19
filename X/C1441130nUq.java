package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441130nUq {
    public static final C945880ac3 LIZ(Function0 onLoading, Function1 onError, Function2 onSuccess) {
        Intrinsics.checkNotNullParameter(onLoading, "onLoading");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        return new C945880ac3(onLoading, onError, onSuccess);
    }
}
