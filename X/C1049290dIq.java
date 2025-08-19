package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.image.ImageModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049290dIq extends AbstractC1038750d1q<C1048040dGp, C1049280dIp> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new StateViewModel<C1048040dGp>(this.LJ, new C1048040dGp(null)) { // from class: X.0dIp
            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
            public final void cl1(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1049730dJY) {
                    kl1(event);
                } else if (event instanceof C1049760dJb) {
                    kl1(event);
                } else {
                    if (!(event instanceof C1057430dVy)) {
                        return;
                    }
                    kl1(event);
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

    public C1049290dIq(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1049280dIp viewModel = (C1049280dIp) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new ImageModule(this.LJ, viewModel);
    }
}
