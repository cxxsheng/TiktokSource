package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentPreviewModule2;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0df5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063080df5 extends AbstractC1038750d1q<C1063070df4, C1063090df6> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new StateViewModel<C1063070df4>(this.LJ, new C1063070df4(null, null)) { // from class: X.0df6
            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
            public final void cl1(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1049760dJb) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 158));
                    return;
                }
                if (event instanceof C1049750dJa) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 158));
                } else if (event instanceof C1057450dW0) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 159));
                } else {
                    if (!(event instanceof C1057440dVz)) {
                        return;
                    }
                    ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 159));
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

    public C1063080df5(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1063090df6 viewModel = (C1063090df6) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new AudioCommentPreviewModule2(this.LJ, viewModel);
    }
}
