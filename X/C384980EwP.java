package X;

import com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewManager;
import kotlin.Function;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* renamed from: X.0EwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C384980EwP implements FlowCollector, FunctionAdapter {
    public final /* synthetic */ PopCardViewManager a;

    public C384980EwP(PopCardViewManager popCardViewManager) {
        this.a = popCardViewManager;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new AdaptedFunctionReference(2, this.a, PopCardViewManager.class, "handleEffect", "handleEffect(Lcom/bytedance/kmp/shopping/live/pop_card/mvi/PopCardEffect;)V", 4);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Object objInvokeSuspend$handleEffect = PopCardViewManager.AnonymousClass2.invokeSuspend$handleEffect(this.a, (AbstractC384930EwK) obj, continuation);
        if (objInvokeSuspend$handleEffect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objInvokeSuspend$handleEffect;
    }
}
