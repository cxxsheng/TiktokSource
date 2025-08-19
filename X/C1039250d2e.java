package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListScrollModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039250d2e extends AbstractC1038750d1q<C1038870d22, C1039260d2f> {
    public final Fragment LJ;
    public final FragmentActivity LJFF;
    public final int LJI;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new C1038350d1C<C1038870d22>() { // from class: X.0d2f
            {
                C1038870d22 c1038870d22 = C1038870d22.LIZ;
            }
        };
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1039260d2f viewModel = (C1039260d2f) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new CommentListScrollModule(this.LJFF, this.LJ, this.LJI, viewModel);
    }

    public C1039250d2e(int i, Fragment fragment, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJ = fragment;
        this.LJFF = activity;
        this.LJI = i;
    }
}
