package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentRecordBtnModule2;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dfM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063250dfM extends AbstractC1038750d1q<C1063270dfO, C1063260dfN> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new StateViewModel<C1063270dfO>(this.LJ, new C1063270dfO(null)) { // from class: X.0dfN
            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
            public final void cl1(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1049750dJa) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, BalanceExecutionNormalLow.ID));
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

    public C1063250dfM(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1063260dfN viewModel = (C1063260dfN) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new AudioCommentRecordBtnModule2(this.LJ, viewModel);
    }
}
