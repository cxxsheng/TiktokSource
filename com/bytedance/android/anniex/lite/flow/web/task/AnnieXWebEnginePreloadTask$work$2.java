package com.bytedance.android.anniex.lite.flow.web.task;

import X.C1528010pky;
import X.C1528080pl5;
import X.C1528140plB;
import android.app.Application;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.anniex.lite.flow.model.PreTaskSchemaModel;
import com.bytedance.android.anniex.lite.flow.web.task.AnnieXWebEnginePreloadTask$work$2$2$1$1;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.bytedance.android.anniex.lite.flow.web.task.AnnieXWebEnginePreloadTask$work$2", f = "AnnieXWebEnginePreloadTask.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class AnnieXWebEnginePreloadTask$work$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1528010pky $input;
    public final /* synthetic */ CoroutineScope $scope;
    public int label;
    public final /* synthetic */ C1528080pl5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXWebEnginePreloadTask$work$2(C1528010pky c1528010pky, CoroutineScope coroutineScope, C1528080pl5 c1528080pl5, Continuation<? super AnnieXWebEnginePreloadTask$work$2> continuation) {
        super(2, continuation);
        this.$input = c1528010pky;
        this.$scope = coroutineScope;
        this.this$0 = c1528080pl5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnnieXWebEnginePreloadTask$work$2(this.$input, this.$scope, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.anniex.lite.flow.web.task.AnnieXWebEnginePreloadTask$work$2$1", f = "AnnieXWebEnginePreloadTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.anniex.lite.flow.web.task.AnnieXWebEnginePreloadTask$work$2$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<AnnieXWebModel, Boolean, Continuation<? super AnnieXWebModel>, Object> {
        public /* synthetic */ Object L$0;
        public /* synthetic */ boolean Z$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        public final Object invoke(AnnieXWebModel annieXWebModel, boolean z, Continuation<? super AnnieXWebModel> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = annieXWebModel;
            anonymousClass1.Z$0 = z;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(AnnieXWebModel annieXWebModel, Boolean bool, Continuation<? super AnnieXWebModel> continuation) {
            return invoke(annieXWebModel, bool.booleanValue(), continuation);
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
            final Application application = BulletEnv.Companion.getInstance().getApplication();
            final C1528140plB c1528140plB = (C1528140plB) this.$input.LIZ(C1528140plB.class);
            Flow flowFlowCombine = FlowKt.flowCombine(c1528140plB.LJ, ((PreTaskSchemaModel) this.$input.LIZ(PreTaskSchemaModel.class)).LJI, new AnonymousClass1(null));
            final CoroutineScope coroutineScope = this.$scope;
            final C1528080pl5 c1528080pl5 = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0pkp
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    AnnieXWebModel annieXWebModel = (AnnieXWebModel) obj2;
                    if (annieXWebModel != null) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        Application application2 = application;
                        C1528080pl5 c1528080pl52 = c1528080pl5;
                        C1528140plB c1528140plB2 = c1528140plB;
                        if (!DefaultWebKitDelegate.s) {
                            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, Dispatchers.getMain(), null, new AnnieXWebEnginePreloadTask$work$2$2$1$1(application2, c1528080pl52, annieXWebModel, c1528140plB2, null), 2, null);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowFlowCombine.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
