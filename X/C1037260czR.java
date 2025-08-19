package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.images.evaluation.EvaluationImagesPreviewModule;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0czR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037260czR extends AbstractC1038750d1q<C1046250dDw, C1046240dDv> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new StateViewModel<C1046250dDw>(this.LJ, new C1046250dDw(null, null)) { // from class: X.0dDv
            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
            public final void cl1(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1049760dJb) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 226));
                } else if (event instanceof C1049750dJa) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 226));
                } else {
                    if (!(event instanceof C1057430dVy)) {
                        return;
                    }
                    ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 227));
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

    public C1037260czR(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1046240dDv viewModel = (C1046240dDv) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (this.LJ.o) {
            return new EvaluationImagesPreviewModule(this.LJ, viewModel);
        }
        return new MultipleImagesPreviewModule(this.LJ, viewModel);
    }
}
