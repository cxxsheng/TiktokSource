package X;

import com.bytedance.ies.popviewmanager.PopViewState;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XcG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC856610XcG implements InterfaceC856630XcI {
    public final C856270Xbi mCallback = new Function4<String, PopViewState, PopViewState, Boolean, Unit>() { // from class: X.0Xbi
        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(String str, PopViewState popViewState, PopViewState popViewState2, Boolean bool) {
            PopViewState from = popViewState;
            PopViewState to = popViewState2;
            bool.booleanValue();
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to, "to");
            this.a.onPopViewStateChanged(from, to);
            return Unit.INSTANCE;
        }
    };
    public final C856600XcF stateWrapper = new C856600XcF(PopViewState.ON_PENDING);

    @Override // X.InterfaceC856630XcI
    public C856600XcF getStateWrapper() {
        return this.stateWrapper;
    }

    public PopViewState getState() {
        return getStateWrapper().LIZ;
    }

    public final void init$popview_release() {
        getStateWrapper().LIZ(this.mCallback);
    }

    public final void release$popview_release() {
        getStateWrapper().LJFF(this.mCallback);
    }

    public final void bindTriggerIdToState$popview_release(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C856600XcF stateWrapper = getStateWrapper();
        stateWrapper.getClass();
        stateWrapper.LIZJ = id;
    }

    public final void bindTaskIdToState$popview_release(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C856600XcF stateWrapper = getStateWrapper();
        stateWrapper.getClass();
        stateWrapper.LIZIZ = id;
        getStateWrapper().LJ = this instanceof AbstractC19821912aE;
    }

    public void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
    }
}
