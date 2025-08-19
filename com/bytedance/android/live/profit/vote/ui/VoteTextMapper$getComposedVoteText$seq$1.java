package com.bytedance.android.live.profit.vote.ui;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

@DebugMetadata(c = "com.bytedance.android.live.profit.vote.ui.VoteTextMapper$getComposedVoteText$seq$1", f = "VoteTextMapper.kt", i = {0, 0}, l = {80}, m = "invokeSuspend", n = {"$this$sequence", "i"}, s = {"L$0", "I$0"})
/* loaded from: classes54.dex */
public final class VoteTextMapper$getComposedVoteText$seq$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Integer>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $nCodePoints;
    public final /* synthetic */ String $rawText;
    public int I$0;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteTextMapper$getComposedVoteText$seq$1(int i, String str, Continuation<? super VoteTextMapper$getComposedVoteText$seq$1> continuation) {
        super(2, continuation);
        this.$nCodePoints = i;
        this.$rawText = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VoteTextMapper$getComposedVoteText$seq$1 voteTextMapper$getComposedVoteText$seq$1 = new VoteTextMapper$getComposedVoteText$seq$1(this.$nCodePoints, this.$rawText, continuation);
        voteTextMapper$getComposedVoteText$seq$1.L$0 = obj;
        return voteTextMapper$getComposedVoteText$seq$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super Integer> sequenceScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002e -> B:6:0x0014). Please report as a decompilation issue!!! */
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
            if (r0 != r3) goto L3d
            int r2 = r5.I$0
            java.lang.Object r0 = r5.L$0
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            kotlin.ResultKt.throwOnFailure(r6)
        L14:
            int r2 = r2 + 1
        L16:
            int r1 = r5.$nCodePoints
            if (r2 >= r1) goto L3a
            java.lang.String r1 = r5.$rawText
            int r1 = r1.codePointAt(r2)
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            r5.L$0 = r0
            r5.I$0 = r2
            r5.label = r3
            java.lang.Object r1 = r0.yield(r1, r5)
            if (r1 != r4) goto L14
            return r4
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r0 = r5.L$0
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            r2 = 0
            goto L16
        L3a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.vote.ui.VoteTextMapper$getComposedVoteText$seq$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
