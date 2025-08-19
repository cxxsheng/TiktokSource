package com.bytedance.android.anniex.lite.flow;

import X.AbstractC1527950pks;
import X.AbstractC1528160plD;
import X.C1527980pkv;
import X.C1528010pky;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.anniex.lite.flow.base.dispatch.IAnnieXPreloadStrategyProvider;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.anniex.lite.flow.AnnieXLynxDispatchManager$dispatchFlow$1", f = "AnnieXLynxDispatchManager.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class AnnieXLynxDispatchManager$dispatchFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1527980pkv $loadFlowTask;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ AnnieXLynxDispatchManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXLynxDispatchManager$dispatchFlow$1(AnnieXLynxDispatchManager annieXLynxDispatchManager, C1527980pkv c1527980pkv, Continuation<? super AnnieXLynxDispatchManager$dispatchFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = annieXLynxDispatchManager;
        this.$loadFlowTask = c1527980pkv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnnieXLynxDispatchManager$dispatchFlow$1(this.this$0, this.$loadFlowTask, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<AbstractC1528160plD> listLJJLIIIJJI;
        AbstractC1527950pks abstractC1527950pks;
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                it = (Iterator) this.L$1;
                abstractC1527950pks = (AbstractC1527950pks) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            IAnnieXPreloadStrategyProvider iAnnieXPreloadStrategyProvider = this.this$0.LJFF;
            if (iAnnieXPreloadStrategyProvider != null && (listLJJLIIIJJI = iAnnieXPreloadStrategyProvider.LJJLIIIJJI(KitType.LYNX, this.$loadFlowTask)) != null) {
                abstractC1527950pks = this.this$0;
                it = listLJJLIIIJJI.iterator();
            }
            return Unit.INSTANCE;
        }
        while (it.hasNext()) {
            AbstractC1528160plD abstractC1528160plD = (AbstractC1528160plD) it.next();
            C1528010pky c1528010pky = abstractC1527950pks.LJ;
            if (c1528010pky != null) {
                CoroutineScope coroutineScope = abstractC1527950pks.LIZLLL;
                this.L$0 = abstractC1527950pks;
                this.L$1 = it;
                this.label = 1;
                if (abstractC1528160plD.LIZ(coroutineScope, c1528010pky, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
