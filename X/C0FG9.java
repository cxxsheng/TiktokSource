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

/* renamed from: X.0FG9, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0FG9 implements FlowCollector, FunctionAdapter {
    public final /* synthetic */ PopCardViewManager a;

    public C0FG9(PopCardViewManager popCardViewManager) {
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
        return new AdaptedFunctionReference(2, this.a, PopCardViewManager.class, "handleStateChange", "handleStateChange(Lcom/bytedance/kmp/shopping/live/pop_card/mvi/PopCardViewState;)V", 4);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Object objInvokeSuspend$handleStateChange = PopCardViewManager.AnonymousClass1.invokeSuspend$handleStateChange(this.a, (C0FG4) obj, continuation);
        if (objInvokeSuspend$handleStateChange != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objInvokeSuspend$handleStateChange;
    }
}
