package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.privacy.PrivacyModule;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dJ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049450dJ6 extends AbstractC1038750d1q<C1049470dJ8, C1049460dJ7> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new StateViewModel<C1049470dJ8>(this.LJ, new C1049470dJ8(null)) { // from class: X.0dJ7
            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
            public final void cl1(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1049760dJb) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 209));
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

    public C1049450dJ6(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1049460dJ7 viewModel = (C1049460dJ7) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new PrivacyModule(this.LJ, viewModel);
    }
}
