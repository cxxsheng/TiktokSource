package androidx.compose.foundation;

import X.C0EYM;
import X.InterfaceC371030EZu;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "androidx.compose.foundation.ClickablePointerInputNode$pointerInput$2", f = "Clickable.kt", i = {}, l = {984}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ClickablePointerInputNode$pointerInput$2 extends SuspendLambda implements Function3<InterfaceC371030EZu, C0EYM, Continuation<? super Unit>, Object> {
    public /* synthetic */ long J$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ClickablePointerInputNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickablePointerInputNode$pointerInput$2(ClickablePointerInputNode clickablePointerInputNode, Continuation<? super ClickablePointerInputNode$pointerInput$2> continuation) {
        super(3, continuation);
        this.this$0 = clickablePointerInputNode;
    }

    /* renamed from: invoke-d-4ec7I, reason: not valid java name */
    public final Object m62invoked4ec7I(InterfaceC371030EZu interfaceC371030EZu, long j, Continuation<? super Unit> continuation) {
        ClickablePointerInputNode$pointerInput$2 clickablePointerInputNode$pointerInput$2 = new ClickablePointerInputNode$pointerInput$2(this.this$0, continuation);
        clickablePointerInputNode$pointerInput$2.L$0 = interfaceC371030EZu;
        clickablePointerInputNode$pointerInput$2.J$0 = j;
        return clickablePointerInputNode$pointerInput$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r2 = 1
            if (r0 == 0) goto L11
            if (r0 != r2) goto L48
            kotlin.ResultKt.throwOnFailure(r13)
        Le:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L11:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r5 = r12.L$0
            X.0EZu r5 = (X.InterfaceC371030EZu) r5
            long r6 = r12.J$0
            androidx.compose.foundation.ClickablePointerInputNode r1 = r12.this$0
            boolean r0 = r1.p
            if (r0 == 0) goto Le
            r12.label = r2
            X.0EYk r8 = r1.q
            if (r8 == 0) goto L45
            X.0EZt r9 = r1.s
            kotlin.jvm.functions.Function0<java.lang.Boolean> r10 = r1.f5059t
            androidx.compose.foundation.ClickableKt$handlePressInteraction$2 r4 = new androidx.compose.foundation.ClickableKt$handlePressInteraction$2
            r11 = 0
            r4.<init>(r5, r6, r8, r9, r10, r11)
            java.lang.Object r1 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r4, r12)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto L3c
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L3c:
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L45
        L42:
            if (r1 != r3) goto Le
            return r3
        L45:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L42
        L48:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.ClickablePointerInputNode$pointerInput$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function3
    public /* synthetic */ Object invoke(InterfaceC371030EZu interfaceC371030EZu, C0EYM c0eym, Continuation<? super Unit> continuation) {
        return m62invoked4ec7I(interfaceC371030EZu, c0eym.LIZ, continuation);
    }
}
