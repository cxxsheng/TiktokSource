package androidx.compose.foundation.gestures;

import X.InterfaceC371240EaF;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "androidx.compose.foundation.gestures.ForEachGestureKt$awaitEachGesture$2", f = "ForEachGesture.kt", i = {0, 1, 2}, l = {104, 107, 112}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope", "$this$awaitPointerEventScope"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes54.dex */
public final class ForEachGestureKt$awaitEachGesture$2 extends RestrictedSuspendLambda implements Function2<InterfaceC371240EaF, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<InterfaceC371240EaF, Continuation<? super Unit>, Object> $block;
    public final /* synthetic */ CoroutineContext $currentContext;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ForEachGestureKt$awaitEachGesture$2(CoroutineContext coroutineContext, Function2<? super InterfaceC371240EaF, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ForEachGestureKt$awaitEachGesture$2> continuation) {
        super(2, continuation);
        this.$currentContext = coroutineContext;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ForEachGestureKt$awaitEachGesture$2 forEachGestureKt$awaitEachGesture$2 = new ForEachGestureKt$awaitEachGesture$2(this.$currentContext, this.$block, continuation);
        forEachGestureKt$awaitEachGesture$2.L$0 = obj;
        return forEachGestureKt$awaitEachGesture$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC371240EaF interfaceC371240EaF, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(interfaceC371240EaF, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0020 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0044 -> B:8:0x0018). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x005c -> B:8:0x0018). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 3
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L5f
            if (r0 == r3) goto L35
            if (r0 == r4) goto L2d
            if (r0 != r5) goto L6b
            java.lang.Object r2 = r7.L$0
            X.0EaF r2 = (X.InterfaceC371240EaF) r2
            kotlin.ResultKt.throwOnFailure(r8)
        L18:
            kotlin.coroutines.CoroutineContext r0 = r7.$currentContext
            boolean r0 = kotlinx.coroutines.JobKt.isActive(r0)
            if (r0 == 0) goto L68
            kotlin.jvm.functions.Function2<X.0EaF, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r7.$block     // Catch: java.util.concurrent.CancellationException -> L4b
            r7.L$0 = r2     // Catch: java.util.concurrent.CancellationException -> L4b
            r7.label = r3     // Catch: java.util.concurrent.CancellationException -> L4b
            java.lang.Object r0 = r0.invoke(r2, r7)     // Catch: java.util.concurrent.CancellationException -> L4b
            if (r0 != r6) goto L3c
            goto L67
        L2d:
            java.lang.Object r2 = r7.L$0
            X.0EaF r2 = (X.InterfaceC371240EaF) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L49
            goto L18
        L35:
            java.lang.Object r2 = r7.L$0
            X.0EaF r2 = (X.InterfaceC371240EaF) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L49
        L3c:
            r7.L$0 = r2     // Catch: java.util.concurrent.CancellationException -> L47
            r7.label = r4     // Catch: java.util.concurrent.CancellationException -> L47
            java.lang.Object r0 = androidx.compose.foundation.gestures.ForEachGestureKt.LIZ(r2, r7)     // Catch: java.util.concurrent.CancellationException -> L47
            if (r0 != r6) goto L18
            goto L73
        L47:
            r1 = move-exception
            goto L4c
        L49:
            r1 = move-exception
            goto L4c
        L4b:
            r1 = move-exception
        L4c:
            kotlin.coroutines.CoroutineContext r0 = r7.$currentContext
            boolean r0 = kotlinx.coroutines.JobKt.isActive(r0)
            if (r0 == 0) goto L74
            r7.L$0 = r2
            r7.label = r5
            java.lang.Object r0 = androidx.compose.foundation.gestures.ForEachGestureKt.LIZ(r2, r7)
            if (r0 != r6) goto L18
            return r6
        L5f:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r2 = r7.L$0
            X.0EaF r2 = (X.InterfaceC371240EaF) r2
            goto L18
        L67:
            return r6
        L68:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L73:
            return r6
        L74:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ForEachGestureKt$awaitEachGesture$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
