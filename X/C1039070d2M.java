package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.commentlist.inputmanager.CommentListInputManagerViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039070d2M extends AbstractC1038750d1q<C1038870d22, CommentListInputManagerViewModel> {
    public final C1047690dGG LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new CommentListInputManagerViewModel(this.LJ);
    }

    public C1039070d2M(C1047690dGG context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJ = context;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new C1039080d2N(C1038870d22.LIZ, viewModel);
    }
}
