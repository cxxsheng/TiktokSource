package com.bytedance.android.ad.sheo;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ad.sheo.SHEngine$parseResource$1$1", f = "SHEngine.kt", i = {}, l = {395}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SHEngine$parseResource$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isMainThread;
    public final /* synthetic */ long $start;
    public final /* synthetic */ String $str;
    public int label;
    public final /* synthetic */ SHEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHEngine$parseResource$1$1(boolean z, SHEngine sHEngine, long j, String str, Continuation<? super SHEngine$parseResource$1$1> continuation) {
        super(2, continuation);
        this.$isMainThread = z;
        this.this$0 = sHEngine;
        this.$start = j;
        this.$str = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SHEngine$parseResource$1$1(this.$isMainThread, this.this$0, this.$start, this.$str, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            if (!this.$isMainThread) {
                this.this$0.monitor.setSwitchThreadDurationBeforeParseTemplate(System.currentTimeMillis() - this.$start);
                this.this$0.monitor.loadTemplateFinish();
            }
            SHEngine sHEngine = this.this$0;
            String str = this.$str;
            this.label = 1;
            if (sHEngine.innerCreateDSLView(str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
