package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.iconlayout.IconLayoutModule;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dZH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059480dZH extends AbstractC1038750d1q<C1059530dZM, C1059490dZI> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new StateViewModel<C1059530dZM>(this.LJ, new C1059530dZM(null, null)) { // from class: X.0dZI
            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
            public final void cl1(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1049730dJY) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 223));
                    return;
                }
                if (event instanceof C1049760dJb) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 223));
                    return;
                }
                if (event instanceof C1049750dJa) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 223));
                    return;
                }
                if (event instanceof C1058780dY9) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 224));
                    return;
                }
                if (event instanceof C1057450dW0) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 224));
                    return;
                }
                if (event instanceof C1057440dVz) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 224));
                } else if (event instanceof C1058790dYA) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 224));
                } else {
                    if (!(event instanceof C1057430dVy)) {
                        return;
                    }
                    ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 224));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(initialState);
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                Intrinsics.checkNotNullParameter(initialState, "initialState");
            }
        };
    }

    public C1059480dZH(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1059490dZI viewModel = (C1059490dZI) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new IconLayoutModule(this.LJ, viewModel);
    }
}
