package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.anim.InputAnimViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063280dfP extends AbstractC1038750d1q<C1063290dfQ, InputAnimViewModel> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new InputAnimViewModel(this.LJ, new C1063290dfQ(null, null, null, null, false, 0, 63));
    }

    public C1063280dfP(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        InputAnimViewModel viewModel = (InputAnimViewModel) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new C1063300dfR(this.LJ, viewModel);
    }
}
