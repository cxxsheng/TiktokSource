package com.bytedance.android.latch.internal;

import com.bytedance.android.latch.internal.LatchStateHolder;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

@DebugMetadata(c = "com.bytedance.android.latch.internal.LatchStateHolder$JsonPath$walkBottomUp$1", f = "LatchStateHolder.kt", i = {0, 0}, l = {176}, m = "invokeSuspend", n = {"$this$sequence", "current"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class LatchStateHolder$JsonPath$walkBottomUp$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super LatchStateHolder.JsonPath>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ LatchStateHolder.JsonPath this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatchStateHolder$JsonPath$walkBottomUp$1(LatchStateHolder.JsonPath jsonPath, Continuation<? super LatchStateHolder$JsonPath$walkBottomUp$1> continuation) {
        super(2, continuation);
        this.this$0 = jsonPath;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LatchStateHolder$JsonPath$walkBottomUp$1 latchStateHolder$JsonPath$walkBottomUp$1 = new LatchStateHolder$JsonPath$walkBottomUp$1(this.this$0, continuation);
        latchStateHolder$JsonPath$walkBottomUp$1.L$0 = obj;
        return latchStateHolder$JsonPath$walkBottomUp$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super LatchStateHolder.JsonPath> sequenceScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002e -> B:6:0x0016). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L31
            if (r0 != r3) goto L3e
            java.lang.Object r2 = r5.L$1
            com.bytedance.android.latch.internal.LatchStateHolder$JsonPath r2 = (com.bytedance.android.latch.internal.LatchStateHolder.JsonPath) r2
            java.lang.Object r0 = r5.L$0
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            kotlin.ResultKt.throwOnFailure(r6)
        L16:
            com.bytedance.android.latch.internal.LatchStateHolder$JsonPath r2 = r2.LIZIZ
        L18:
            if (r2 == 0) goto L3b
            com.bytedance.android.latch.internal.LatchStateHolder$JsonPath r1 = com.bytedance.android.latch.internal.LatchStateHolder.JsonPath.LIZJ
            com.bytedance.android.latch.internal.LatchStateHolder$JsonPath r1 = com.bytedance.android.latch.internal.LatchStateHolder.JsonPath.LIZJ
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 != 0) goto L3b
            r5.L$0 = r0
            r5.L$1 = r2
            r5.label = r3
            java.lang.Object r1 = r0.yield(r2, r5)
            if (r1 != r4) goto L16
            return r4
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r0 = r5.L$0
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            com.bytedance.android.latch.internal.LatchStateHolder$JsonPath r2 = r5.this$0
            goto L18
        L3b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.latch.internal.LatchStateHolder$JsonPath$walkBottomUp$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
