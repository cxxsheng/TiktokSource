package com.bytedance.android.live.broadcastgame.common.utils;

import X.C1463530o4y;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.sequences.SequenceScope;

@DebugMetadata(c = "com.bytedance.android.live.broadcastgame.common.utils.LiveOpenFeatureMutexHelper$provideOpenFeatureStartUpMutexStrategy$1", f = "LiveOpenFeatureMutexHelper.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveOpenFeatureMutexHelper$provideOpenFeatureStartUpMutexStrategy$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Function0<? extends Boolean>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1463530o4y $gameItem;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveOpenFeatureMutexHelper$provideOpenFeatureStartUpMutexStrategy$1(C1463530o4y c1463530o4y, Continuation<? super LiveOpenFeatureMutexHelper$provideOpenFeatureStartUpMutexStrategy$1> continuation) {
        super(2, continuation);
        this.$gameItem = c1463530o4y;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveOpenFeatureMutexHelper$provideOpenFeatureStartUpMutexStrategy$1 liveOpenFeatureMutexHelper$provideOpenFeatureStartUpMutexStrategy$1 = new LiveOpenFeatureMutexHelper$provideOpenFeatureStartUpMutexStrategy$1(this.$gameItem, continuation);
        liveOpenFeatureMutexHelper$provideOpenFeatureStartUpMutexStrategy$1.L$0 = obj;
        return liveOpenFeatureMutexHelper$provideOpenFeatureStartUpMutexStrategy$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(SequenceScope<? super Function0<? extends Boolean>> sequenceScope, Continuation<? super Unit> continuation) {
        return invoke2((SequenceScope<? super Function0<Boolean>>) sequenceScope, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(SequenceScope<? super Function0<Boolean>> sequenceScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new ALambdaS861S0100000_30(this.$gameItem, 332));
            this.label = 1;
            if (sequenceScope.yieldAll(listMutableListOf, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
