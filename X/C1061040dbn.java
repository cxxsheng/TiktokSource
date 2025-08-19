package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dbn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061040dbn extends AbstractC1038750d1q<C1061060dbp, C1061050dbo> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new StateViewModel<C1061060dbp>(this.LJ, new C1061060dbp(null, null)) { // from class: X.0dbo
            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
            public final void cl1(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1049760dJb) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 212));
                    return;
                }
                if (event instanceof C1049750dJa) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 212));
                } else if (event instanceof C1057450dW0) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 213));
                } else {
                    if (!(event instanceof C1057430dVy)) {
                        return;
                    }
                    ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 213));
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

    public C1061040dbn(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1061050dbo viewModel = (C1061050dbo) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new EmojiGifModule(this.LJ, viewModel);
    }
}
