package X;

import com.bytedance.jedi.arch.JediUnitEvent;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKExt$startScan$1;
import kotlin.Function;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* renamed from: X.098A, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C098A implements FlowCollector, FunctionAdapter {
    public final /* synthetic */ Function1<JediUnitEvent, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C098A(Function1<? super JediUnitEvent, Unit> function1) {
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
        return new FunctionReferenceImpl(2, this.a, Intrinsics.Kotlin.class, "suspendConversion0", "invokeSuspend$suspendConversion0(Lkotlin/jvm/functions/Function1;Lcom/bytedance/jedi/arch/JediUnitEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Object objInvokeSuspend$suspendConversion0 = ILASDKExt$startScan$1.invokeSuspend$suspendConversion0(this.a, (JediUnitEvent) obj, continuation);
        if (objInvokeSuspend$suspendConversion0 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objInvokeSuspend$suspendConversion0;
    }
}
