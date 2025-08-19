package X;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* renamed from: X.09Ff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2382809Ff {
    public static void LIZ(CoroutineScope coroutineScope, Function2 block) {
        EmptyCoroutineContext coroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineStart start = CoroutineStart.DEFAULT;
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt.launch(coroutineScope, new C2383009Fh(CoroutineExceptionHandler.Key, null).plus(coroutineContext), start, block);
    }
}
