package X;

import X.InterfaceC23656098p;
import com.ss.android.ugc.aweme.kiwi.redux.QMiddlewareDelegate$processAsync$3;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aIw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934030aIw<State, TargetAction extends InterfaceC23656098p> implements InterfaceC934040aIx<State> {
    public final InterfaceC934050aIy<State, TargetAction> LIZ;

    public C934030aIw(InterfaceC934050aIy<State, TargetAction> middleware) {
        Intrinsics.checkNotNullParameter(middleware, "middleware");
        this.LIZ = middleware;
    }

    @Override // X.InterfaceC934040aIx
    public final State LIZIZ(C0M4N dispatcher, State state, InterfaceC23656098p action) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(action, "action");
        return state;
    }

    @Override // X.InterfaceC934040aIx
    public final Object LIZ(QStateViewModel qStateViewModel, InterfaceC374080Eep interfaceC374080Eep, InterfaceC23656098p interfaceC23656098p, Continuation continuation) {
        Object objInvoke;
        InterfaceC934050aIy<State, TargetAction> interfaceC934050aIy = this.LIZ;
        ALambdaS906S0100000_22 aLambdaS906S0100000_22 = new ALambdaS906S0100000_22(interfaceC374080Eep, 579);
        QMiddlewareDelegate$processAsync$3 qMiddlewareDelegate$processAsync$3 = new QMiddlewareDelegate$processAsync$3(this, qStateViewModel, interfaceC374080Eep, null);
        Intrinsics.checkNotNullParameter(interfaceC934050aIy, "<this>");
        if (interfaceC934050aIy.LIZ().isInstance(interfaceC23656098p)) {
            Intrinsics.checkNotNull(interfaceC23656098p, "null cannot be cast to non-null type TargetAction of com.ss.android.ugc.aweme.kiwi.redux.MiddlewareKt.autoCast");
            objInvoke = qMiddlewareDelegate$processAsync$3.invoke(interfaceC23656098p, (Continuation<? super Unit>) continuation);
            if (objInvoke != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objInvoke = Unit.INSTANCE;
            }
        } else {
            aLambdaS906S0100000_22.invoke(interfaceC23656098p);
            objInvoke = Unit.INSTANCE;
        }
        if (objInvoke != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objInvoke;
    }
}
