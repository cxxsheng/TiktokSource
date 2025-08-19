package com.bytedance.android.accessibilityLib_Core.processor;

import com.bytedance.android.accessibilityLib_Core.config.remote.step.ApplyStep;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.accessibilityLib_Core.processor.RemoteConfigProcessor$process$1", f = "RemoteConfigProcessor.kt", i = {0}, l = {66}, m = "invokeSuspend", n = {"start$iv"}, s = {"J$0"})
/* loaded from: classes6.dex */
public final class RemoteConfigProcessor$process$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $update;
    public long J$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteConfigProcessor$process$1(boolean z, Continuation<? super RemoteConfigProcessor$process$1> continuation) {
        super(2, continuation);
        this.$update = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RemoteConfigProcessor$process$1(this.$update, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            boolean z = this.$update;
            jCurrentTimeMillis = System.currentTimeMillis();
            ApplyStep applyStep = (ApplyStep) RemoteConfigProcessor.LIZJ.getValue();
            Boolean boolBoxBoolean = Boxing.boxBoolean(z);
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            if (applyStep.LIZ(boolBoxBoolean, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remoteConfig apply end, cost time = ");
        sb.append(jCurrentTimeMillis2);
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
