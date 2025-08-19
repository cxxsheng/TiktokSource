package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d0I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037790d0I extends AbstractC1038750d1q<C1037770d0G, C1037780d0H> {
    public final C1047690dGG LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new C1038620d1d<C1037770d0G>(this.LJ, new C1037770d0G(null)) { // from class: X.0d0H
            @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
            public final void cl1(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1047950dGg) {
                    if (!C1037450czk.LIZ) {
                        kl1(event);
                        return;
                    } else {
                        ll1(AFLambdaS382S0000000_24.get$arr$(34));
                        return;
                    }
                }
                if (!(event instanceof C1057450dW0)) {
                    return;
                }
                if (!C1037450czk.LIZ) {
                    kl1(event);
                } else {
                    ll1(AFLambdaS382S0000000_24.get$arr$(34));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(initialState);
                Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
                Intrinsics.checkNotNullParameter(initialState, "initialState");
            }
        };
    }

    public C1037790d0I(C1047690dGG context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJ = context;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1037780d0H viewModel = (C1037780d0H) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new C1037800d0J(this.LJ, viewModel);
    }
}
