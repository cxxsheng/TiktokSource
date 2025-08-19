package com.bytedance.android.anniex.lite.task;

import X.C1528010pky;
import X.C1528100pl7;
import X.C1528150plC;
import android.net.Uri;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.utils.IAnnieXLatchService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.bytedance.android.anniex.lite.task.AnnieXLatchTask$work$2", f = "AnnieXLatchTask.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class AnnieXLatchTask$work$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1528010pky $input;
    public int label;
    public final /* synthetic */ C1528100pl7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXLatchTask$work$2(C1528010pky c1528010pky, C1528100pl7 c1528100pl7, Continuation<? super AnnieXLatchTask$work$2> continuation) {
        super(2, continuation);
        this.$input = c1528010pky;
        this.this$0 = c1528100pl7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnnieXLatchTask$work$2(this.$input, this.this$0, continuation);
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
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            StateFlow<SchemaModelUnion> stateFlow = ((C1528150plC) this.$input.LIZ(C1528150plC.class)).LIZJ;
            final C1528100pl7 c1528100pl7 = this.this$0;
            FlowCollector<? super SchemaModelUnion> flowCollector = new FlowCollector() { // from class: X.0pkr
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    SchemaModelUnion schemaModelUnion = (SchemaModelUnion) obj2;
                    if (schemaModelUnion != null) {
                        C1528100pl7 c1528100pl72 = c1528100pl7;
                        Uri originUrl = schemaModelUnion.LIZ.getOriginUrl();
                        AnnieX annieX = AnnieX.INSTANCE;
                        String str = c1528100pl72.LIZ.LIZIZ;
                        annieX.getClass();
                        IAnnieXLatchService iAnnieXLatchService = (IAnnieXLatchService) AnnieX.LJI(IAnnieXLatchService.class, str);
                        if (iAnnieXLatchService != null && iAnnieXLatchService.LJJJLZIJ(originUrl)) {
                            iAnnieXLatchService.LJIJJ(originUrl, c1528100pl72.LIZ.LIZJ, null);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
