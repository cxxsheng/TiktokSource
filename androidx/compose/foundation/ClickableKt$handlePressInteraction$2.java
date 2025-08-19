package androidx.compose.foundation;

import X.C371020EZt;
import X.InterfaceC370670EYk;
import X.InterfaceC371030EZu;
import com.xiaomi.push.BuildConfig;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "androidx.compose.foundation.ClickableKt$handlePressInteraction$2", f = "Clickable.kt", i = {0, 1, 2}, l = {307, 309, 316, 317, 326}, m = "invokeSuspend", n = {"delayJob", "success", BuildConfig.BUILD_TYPE}, s = {"L$0", "Z$0", "L$0"})
/* loaded from: classes54.dex */
public final class ClickableKt$handlePressInteraction$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Boolean> $delayPressInteraction;
    public final /* synthetic */ C371020EZt $interactionData;
    public final /* synthetic */ InterfaceC370670EYk $interactionSource;
    public final /* synthetic */ long $pressPoint;
    public final /* synthetic */ InterfaceC371030EZu $this_handlePressInteraction;
    public /* synthetic */ Object L$0;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableKt$handlePressInteraction$2(InterfaceC371030EZu interfaceC371030EZu, long j, InterfaceC370670EYk interfaceC370670EYk, C371020EZt c371020EZt, Function0<Boolean> function0, Continuation<? super ClickableKt$handlePressInteraction$2> continuation) {
        super(2, continuation);
        this.$this_handlePressInteraction = interfaceC371030EZu;
        this.$pressPoint = j;
        this.$interactionSource = interfaceC370670EYk;
        this.$interactionData = c371020EZt;
        this.$delayPressInteraction = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClickableKt$handlePressInteraction$2 clickableKt$handlePressInteraction$2 = new ClickableKt$handlePressInteraction$2(this.$this_handlePressInteraction, this.$pressPoint, this.$interactionSource, this.$interactionData, this.$delayPressInteraction, continuation);
        clickableKt$handlePressInteraction$2.L$0 = obj;
        return clickableKt$handlePressInteraction$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a6 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r8 = r22
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r4 = r21
            int r6 = r4.label
            r0 = 5
            r2 = 4
            r5 = 3
            r7 = 2
            r1 = 1
            r14 = 0
            if (r6 == 0) goto L24
            if (r6 == r1) goto L53
            if (r6 == r7) goto L73
            if (r6 == r5) goto L93
            if (r6 == r2) goto Lc8
            if (r6 == r0) goto Lc8
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L24:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r15 = r4.L$0
            kotlinx.coroutines.CoroutineScope r15 = (kotlinx.coroutines.CoroutineScope) r15
            androidx.compose.foundation.ClickableKt$handlePressInteraction$2$delayJob$1 r8 = new androidx.compose.foundation.ClickableKt$handlePressInteraction$2$delayJob$1
            kotlin.jvm.functions.Function0<java.lang.Boolean> r9 = r4.$delayPressInteraction
            long r10 = r4.$pressPoint
            X.0EYk r12 = r4.$interactionSource
            X.0EZt r13 = r4.$interactionData
            r8.<init>(r9, r10, r12, r13, r14)
            r16 = r14
            r17 = r14
            r18 = r8
            r19 = r5
            r20 = r14
            kotlinx.coroutines.Job r6 = kotlinx.coroutines.BuildersKt.launch$default(r15, r16, r17, r18, r19, r20)
            X.0EZu r0 = r4.$this_handlePressInteraction
            r4.L$0 = r6
            r4.label = r1
            java.lang.Object r8 = r0.LJJIIJZLJL(r4)
            if (r8 != r3) goto L5a
            return r3
        L53:
            java.lang.Object r6 = r4.L$0
            kotlinx.coroutines.Job r6 = (kotlinx.coroutines.Job) r6
            kotlin.ResultKt.throwOnFailure(r8)
        L5a:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r1 = r8.booleanValue()
            boolean r0 = r6.isActive()
            if (r0 == 0) goto La7
            r4.L$0 = r14
            r4.Z$0 = r1
            r4.label = r7
            java.lang.Object r0 = kotlinx.coroutines.JobKt.cancelAndJoin(r6, r4)
            if (r0 != r3) goto L78
            return r3
        L73:
            boolean r1 = r4.Z$0
            kotlin.ResultKt.throwOnFailure(r8)
        L78:
            if (r1 == 0) goto Lcb
            X.0EZs r6 = new X.0EZs
            long r0 = r4.$pressPoint
            r6.<init>(r0)
            X.0EZo r1 = new X.0EZo
            r1.<init>(r6)
            X.0EYk r0 = r4.$interactionSource
            r4.L$0 = r1
            r4.label = r5
            java.lang.Object r0 = r0.LIZJ(r6, r4)
            if (r0 != r3) goto L9a
            return r3
        L93:
            java.lang.Object r1 = r4.L$0
            X.0EZo r1 = (X.C370970EZo) r1
            kotlin.ResultKt.throwOnFailure(r8)
        L9a:
            X.0EYk r0 = r4.$interactionSource
            r4.L$0 = r14
            r4.label = r2
            java.lang.Object r0 = r0.LIZJ(r1, r4)
            if (r0 != r3) goto Lcb
            return r3
        La7:
            X.0EZt r0 = r4.$interactionData
            X.0EZs r0 = r0.LIZIZ
            if (r0 == 0) goto Lcb
            X.0EYk r2 = r4.$interactionSource
            if (r1 == 0) goto Lc2
            X.0EZo r1 = new X.0EZo
            r1.<init>(r0)
        Lb6:
            r4.L$0 = r14
            r0 = 5
            r4.label = r0
            java.lang.Object r0 = r2.LIZJ(r1, r4)
            if (r0 != r3) goto Lcb
            return r3
        Lc2:
            X.0EZn r1 = new X.0EZn
            r1.<init>(r0)
            goto Lb6
        Lc8:
            kotlin.ResultKt.throwOnFailure(r8)
        Lcb:
            X.0EZt r0 = r4.$interactionData
            r0.LIZIZ = r14
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.ClickableKt$handlePressInteraction$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
