package com.bytedance.android.live.core.utils;

import android.util.SparseArray;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: Add missing generic type declarations: [E] */
@DebugMetadata(c = "com.bytedance.android.live.core.utils.KotlinUtilsKt$valueSequence$1", f = "KotlinUtils.kt", i = {0, 0}, l = {93}, m = "invokeSuspend", n = {"$this$sequence", "i"}, s = {"L$0", "I$0"})
/* loaded from: classes54.dex */
public final class KotlinUtilsKt$valueSequence$1<E> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super E>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SparseArray<E> $this_valueSequence;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinUtilsKt$valueSequence$1(SparseArray<E> sparseArray, Continuation<? super KotlinUtilsKt$valueSequence$1> continuation) {
        super(2, continuation);
        this.$this_valueSequence = sparseArray;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        KotlinUtilsKt$valueSequence$1 kotlinUtilsKt$valueSequence$1 = new KotlinUtilsKt$valueSequence$1(this.$this_valueSequence, continuation);
        kotlinUtilsKt$valueSequence$1.L$0 = obj;
        return kotlinUtilsKt$valueSequence$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super E> sequenceScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x002c -> B:6:0x0016). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L2f
            if (r0 != r4) goto L41
            int r3 = r6.I$1
            int r2 = r6.I$0
            java.lang.Object r1 = r6.L$0
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            kotlin.ResultKt.throwOnFailure(r7)
        L16:
            int r2 = r2 + 1
        L18:
            if (r2 >= r3) goto L3e
            android.util.SparseArray<E> r0 = r6.$this_valueSequence
            java.lang.Object r0 = r0.valueAt(r2)
            r6.L$0 = r1
            r6.I$0 = r2
            r6.I$1 = r3
            r6.label = r4
            java.lang.Object r0 = r1.yield(r0, r6)
            if (r0 != r5) goto L16
            return r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r1 = r6.L$0
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            android.util.SparseArray<E> r0 = r6.$this_valueSequence
            int r3 = r0.size()
            r2 = 0
            goto L18
        L3e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L41:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.utils.KotlinUtilsKt$valueSequence$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
