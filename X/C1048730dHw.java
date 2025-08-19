package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.videocomment.VideoCommentModule;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048730dHw extends AbstractC1038750d1q<C1048750dHy, C1048740dHx> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new StateViewModel<C1048750dHy>(this.LJ, new C1048750dHy(null)) { // from class: X.0dHx
            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
            public final void cl1(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1049730dJY) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 234));
                } else if (event instanceof C1049760dJb) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 234));
                } else {
                    if (!(event instanceof C1049750dJa)) {
                        return;
                    }
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 234));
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

    public C1048730dHw(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1048740dHx viewModel = (C1048740dHx) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new VideoCommentModule(this.LJ, viewModel);
    }
}
