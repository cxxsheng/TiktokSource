package X;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* renamed from: X.0Eeb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373940Eeb {
    public static Job LIZ(CoroutineScope coroutineScope, CoroutineContext context, Function2 function2, Function2 block, int i) {
        CoroutineStart start;
        if ((i & 1) != 0) {
            context = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            start = CoroutineStart.DEFAULT;
        } else {
            start = null;
        }
        if ((i & 4) != 0) {
            function2 = AFLambdaS421S0000000_8.get$arr$(74);
        }
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(block, "block");
        if (function2 != null) {
            context = context.plus(new C372790Eck(CoroutineExceptionHandler.Key, function2));
        }
        return BuildersKt.launch(coroutineScope, context, start, block);
    }
}
