package com.bytedance.android.anniex.detect;

import X.C0LTW;
import X.C0LTX;
import X.C547650LTc;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.AnnieXBlankDetector$asFlow$1", f = "AnnieXBlankDetector.kt", i = {0, 0, 0, 2}, l = {32, MotionEventCompat.AXIS_GENERIC_11, 55, 60}, m = "invokeSuspend", n = {"$this$flow", "viewRef", "snapShotContext", "$this$flow"}, s = {"L$0", "L$1", "L$2", "L$0"})
/* loaded from: classes6.dex */
public final class AnnieXBlankDetector$asFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super C547650LTc>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C547650LTc $detectionStatus;
    public final /* synthetic */ View $view;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ C0LTW this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXBlankDetector$asFlow$1(View view, C0LTW c0ltw, C547650LTc c547650LTc, Continuation<? super AnnieXBlankDetector$asFlow$1> continuation) {
        super(2, continuation);
        this.$view = view;
        this.this$0 = c0ltw;
        this.$detectionStatus = c547650LTc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AnnieXBlankDetector$asFlow$1 annieXBlankDetector$asFlow$1 = new AnnieXBlankDetector$asFlow$1(this.$view, this.this$0, this.$detectionStatus, continuation);
        annieXBlankDetector$asFlow$1.L$0 = obj;
        return annieXBlankDetector$asFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C547650LTc> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.anniex.detect.AnnieXBlankDetector$asFlow$1$3", f = "AnnieXBlankDetector.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.anniex.detect.AnnieXBlankDetector$asFlow$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0LTX $context;
        public int label;
        public final /* synthetic */ C0LTW this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(C0LTW c0ltw, C0LTX c0ltx, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = c0ltw;
            this.$context = c0ltx;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$context, continuation);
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
                DetectionPipeline detectionPipeline = this.this$0.LIZIZ;
                C0LTX c0ltx = this.$context;
                this.label = 1;
                if (detectionPipeline.LIZ(c0ltx, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$context.LIZIZ.LIZ = true;
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5 A[RETURN] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.ref.Reference] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.detect.AnnieXBlankDetector$asFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
