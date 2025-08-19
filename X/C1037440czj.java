package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0czj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037440czj extends AbstractC1038750d1q<C1037420czh, C1037460czl> {
    public final C1047690dGG LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new C1037460czl(this.LJ, new C1037420czh(null));
    }

    public C1037440czj(C1047690dGG context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJ = context;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1037460czl viewModel = (C1037460czl) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new C1037430czi(this.LJ, viewModel);
    }
}
