package com.bytedance.android.anniex.lite.task;

import X.C1525850phU;
import X.C1528010pky;
import X.C1528090pl6;
import X.C1528150plC;
import android.net.Uri;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.bytedance.android.anniex.lite.task.AnnieXCacheParamTask$work$2", f = "AnnieXCacheParamTask.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class AnnieXCacheParamTask$work$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1528010pky $input;
    public int label;
    public final /* synthetic */ C1528090pl6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXCacheParamTask$work$2(C1528010pky c1528010pky, C1528090pl6 c1528090pl6, Continuation<? super AnnieXCacheParamTask$work$2> continuation) {
        super(2, continuation);
        this.$input = c1528010pky;
        this.this$0 = c1528090pl6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnnieXCacheParamTask$work$2(this.$input, this.this$0, continuation);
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
            C1528150plC c1528150plC = (C1528150plC) this.$input.LIZ(C1528150plC.class);
            StateFlow<SchemaModelUnion> stateFlow = c1528150plC.LIZJ;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, c1528150plC, null);
            this.label = 1;
            if (FlowKt.collectLatest(stateFlow, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.android.anniex.lite.task.AnnieXCacheParamTask$work$2$1", f = "AnnieXCacheParamTask.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.anniex.lite.task.AnnieXCacheParamTask$work$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<SchemaModelUnion, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1528150plC $loadStateModel;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ C1528090pl6 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1528090pl6 c1528090pl6, C1528150plC c1528150plC, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c1528090pl6;
            this.$loadStateModel = c1528150plC;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$loadStateModel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SchemaModelUnion schemaModelUnion, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(schemaModelUnion, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Map<String, Object> mapLIZJ;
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
                SchemaModelUnion schemaModelUnion = (SchemaModelUnion) this.L$0;
                if (schemaModelUnion != null) {
                    Uri originUrl = schemaModelUnion.LIZ.getOriginUrl();
                    String strLIZIZ = C1525850phU.LIZIZ(originUrl);
                    if (strLIZIZ == null) {
                        return Unit.INSTANCE;
                    }
                    if (IConditionCallKt.enableWebcastLitePageGlobalPropsFix() && RouterServiceKt.getQueryParameterSafely(originUrl, "flow_page_cache_param") != null) {
                        Uri uriBuild = originUrl.buildUpon().appendQueryParameter("enable_lite_page_annie_cache_param", ProfileManager.VERSION).build();
                        AnnieX annieX = AnnieX.INSTANCE;
                        String str = this.this$0.LIZ.LIZIZ;
                        annieX.getClass();
                        IAnnieXBizPropsProvider iAnnieXBizPropsProvider = (IAnnieXBizPropsProvider) AnnieX.LJI(IAnnieXBizPropsProvider.class, str);
                        if (iAnnieXBizPropsProvider != null) {
                            mapLIZJ = iAnnieXBizPropsProvider.LIZJ(uriBuild.toString(), strLIZIZ);
                        } else {
                            mapLIZJ = null;
                        }
                        C1528150plC c1528150plC = this.$loadStateModel;
                        this.label = 1;
                        Object objEmit = c1528150plC.LJII.emit(mapLIZJ, this);
                        if (objEmit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objEmit = Unit.INSTANCE;
                        }
                        if (objEmit == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }
}
