package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.GroupChatModule;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056570dUa extends AbstractC1038750d1q<C1056590dUc, C1056580dUb> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new StateViewModel<C1056590dUc>(this.LJ, new C1056590dUc(null)) { // from class: X.0dUb
            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
            public final void cl1(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1049760dJb) {
                    ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 218));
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

    public C1056570dUa(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1056580dUb viewModel = (C1056580dUb) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new GroupChatModule(this.LJ, viewModel);
    }
}
