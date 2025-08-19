package com.bytedance.android.anniex.lite.task;

import X.C1528010pky;
import X.C1528070pl4;
import X.C1528150plC;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.anniex.lite.flow.model.PreTaskSchemaModel;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.bytedance.android.anniex.lite.task.AnnieXLynxEnginePreloadTask$work$2", f = "AnnieXLynxEnginePreloadTask.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class AnnieXLynxEnginePreloadTask$work$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1528010pky $input;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1528070pl4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXLynxEnginePreloadTask$work$2(C1528010pky c1528010pky, C1528070pl4 c1528070pl4, Continuation<? super AnnieXLynxEnginePreloadTask$work$2> continuation) {
        super(2, continuation);
        this.$input = c1528010pky;
        this.this$0 = c1528070pl4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AnnieXLynxEnginePreloadTask$work$2 annieXLynxEnginePreloadTask$work$2 = new AnnieXLynxEnginePreloadTask$work$2(this.$input, this.this$0, continuation);
        annieXLynxEnginePreloadTask$work$2.L$0 = obj;
        return annieXLynxEnginePreloadTask$work$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.anniex.lite.task.AnnieXLynxEnginePreloadTask$work$2$1", f = "AnnieXLynxEnginePreloadTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.anniex.lite.task.AnnieXLynxEnginePreloadTask$work$2$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<AnnieXLynxModel, Boolean, Continuation<? super AnnieXLynxModel>, Object> {
        public /* synthetic */ Object L$0;
        public /* synthetic */ boolean Z$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        public final Object invoke(AnnieXLynxModel annieXLynxModel, boolean z, Continuation<? super AnnieXLynxModel> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = annieXLynxModel;
            anonymousClass1.Z$0 = z;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(AnnieXLynxModel annieXLynxModel, Boolean bool, Continuation<? super AnnieXLynxModel> continuation) {
            return invoke(annieXLynxModel, bool.booleanValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                if (!this.Z$0) {
                    return null;
                }
                return obj2;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            C1528150plC c1528150plC = (C1528150plC) this.$input.LIZ(C1528150plC.class);
            Flow flowFlowCombine = FlowKt.flowCombine(c1528150plC.LJ, ((PreTaskSchemaModel) this.$input.LIZ(PreTaskSchemaModel.class)).LJI, new AnonymousClass1(null));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(c1528150plC, coroutineScope, this.this$0);
            this.label = 1;
            if (flowFlowCombine.collect(anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: com.bytedance.android.anniex.lite.task.AnnieXLynxEnginePreloadTask$work$2$2, reason: invalid class name */
    public static final class AnonymousClass2<T> implements FlowCollector {
        public final /* synthetic */ C1528150plC a;
        public final /* synthetic */ CoroutineScope b;
        public final /* synthetic */ C1528070pl4 c;

        public AnonymousClass2(C1528150plC c1528150plC, CoroutineScope coroutineScope, C1528070pl4 c1528070pl4) {
            this.a = c1528150plC;
            this.b = coroutineScope;
            this.c = c1528070pl4;
        }

        /* JADX WARN: Removed duplicated region for block: B:65:0x01a9  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(com.bytedance.android.anniex.model.AnnieXLynxModel r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
            /*
                Method dump skipped, instructions count: 445
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.lite.task.AnnieXLynxEnginePreloadTask$work$2.AnonymousClass2.emit(com.bytedance.android.anniex.model.AnnieXLynxModel, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
