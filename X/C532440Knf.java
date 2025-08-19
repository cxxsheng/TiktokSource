package X;

import com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework.LPPSpeedControlAbilityModule$initLPPToFastSpeed$1;
import kotlin.Function;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* renamed from: X.0Knf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public /* synthetic */ class C532440Knf implements FlowCollector, FunctionAdapter {
    public final /* synthetic */ Function1<AbstractC1680200tiR, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C532440Knf(Function1<? super AbstractC1680200tiR, Unit> function1) {
        this.a = function1;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(2, this.a, Intrinsics.Kotlin.class, "suspendConversion2", "invokeSuspend$suspendConversion2(Lkotlin/jvm/functions/Function1;Lcom/ss/android/ugc/aweme/feed/lpp2fastspeed/LPP2FastSpeedState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Object objInvokeSuspend$suspendConversion2 = LPPSpeedControlAbilityModule$initLPPToFastSpeed$1.invokeSuspend$suspendConversion2(this.a, (AbstractC1680200tiR) obj, continuation);
        if (objInvokeSuspend$suspendConversion2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objInvokeSuspend$suspendConversion2;
    }
}
