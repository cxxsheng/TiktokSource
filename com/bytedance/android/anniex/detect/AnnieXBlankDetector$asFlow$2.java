package com.bytedance.android.anniex.detect;

import X.C547650LTc;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.AnnieXBlankDetector$asFlow$2", f = "AnnieXBlankDetector.kt", i = {}, l = {IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AnnieXBlankDetector$asFlow$2 extends SuspendLambda implements Function3<FlowCollector<? super C547650LTc>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C547650LTc $detectionStatus;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXBlankDetector$asFlow$2(C547650LTc c547650LTc, Continuation<? super AnnieXBlankDetector$asFlow$2> continuation) {
        super(3, continuation);
        this.$detectionStatus = c547650LTc;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super C547650LTc> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        AnnieXBlankDetector$asFlow$2 annieXBlankDetector$asFlow$2 = new AnnieXBlankDetector$asFlow$2(this.$detectionStatus, continuation);
        annieXBlankDetector$asFlow$2.L$0 = flowCollector;
        annieXBlankDetector$asFlow$2.L$1 = th;
        return annieXBlankDetector$asFlow$2.invokeSuspend(Unit.INSTANCE);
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
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Throwable th = (Throwable) this.L$1;
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("检测异常: ");
            sb.append(th.getMessage());
            hybridLogger.e("AnnieXBlankDetect", StringBuilderCache.release(sb), null, null);
            C547650LTc c547650LTc = this.$detectionStatus;
            c547650LTc.LIZ = false;
            StringBuilder sb2 = c547650LTc.LJIIL;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Detection EXCEPTION: ");
            sb3.append(th.getMessage());
            sb2.append(StringBuilderCache.release(sb3));
            sb2.append('\n');
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(c547650LTc, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
