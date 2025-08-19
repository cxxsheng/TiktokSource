package com.bytedance.android.live.impl;

import X.C908450Zdg;
import com.bytedance.android.live.impl.processor.BaseFactorProcessor;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.live.impl.StrategyManager$updateCharacter$3$1", f = "StrategyManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class StrategyManager$updateCharacter$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Map<String, Object>> $characterCache;
    public final /* synthetic */ Ref.ObjectRef<C908450Zdg<Object>> $data;
    public final /* synthetic */ String $faName;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrategyManager$updateCharacter$3$1(String str, Ref.ObjectRef<C908450Zdg<Object>> objectRef, Ref.ObjectRef<Map<String, Object>> objectRef2, Continuation<? super StrategyManager$updateCharacter$3$1> continuation) {
        super(2, continuation);
        this.$faName = str;
        this.$data = objectRef;
        this.$characterCache = objectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StrategyManager$updateCharacter$3$1(this.$faName, this.$data, this.$characterCache, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Map<String, BaseFactorProcessor> map = StrategyManager.LIZJ;
            if (map.containsKey(this.$faName)) {
                BaseFactorProcessor baseFactorProcessor = (BaseFactorProcessor) ((LinkedHashMap) map).get(this.$faName);
                if (baseFactorProcessor != null) {
                    baseFactorProcessor.LJI(this.$faName, this.$data.element, this.$characterCache.element, StrategyManager.LJIIJJI);
                }
            } else {
                StrategyManager.LIZLLL.LJI(this.$faName, this.$data.element, this.$characterCache.element, StrategyManager.LJIIJJI);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
