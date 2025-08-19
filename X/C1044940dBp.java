package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListRecyclerUiModule;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044940dBp extends AbstractC1038750d1q<CommentListModuleState, CommentListRecyclerViewModel> {
    public final Fragment LJ;
    public final FragmentActivity LJFF;
    public final String LJI;
    public final C1047690dGG LJII;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        C1047690dGG c1047690dGG;
        if (Intrinsics.areEqual(this.LJI, "COMMENT_MANAGER")) {
            CommentListRecyclerViewModel commentListRecyclerViewModel = C0BMF.LIZ(this.LJFF).Zk1().LIZ;
            commentListRecyclerViewModel.g.LJIIIZ = C1041290d5w.LIZIZ(this.LJFF);
            FragmentActivity lifecycleOwner = this.LJFF;
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            StateViewModel.jl1(InterfaceC1043310d9C.class, commentListRecyclerViewModel, lifecycleOwner);
            StateViewModel.jl1(InterfaceC1044930dBo.class, commentListRecyclerViewModel, lifecycleOwner);
            StateViewModel.jl1(InterfaceC1047410dFo.class, commentListRecyclerViewModel, lifecycleOwner);
            FragmentActivity fragmentActivity = this.LJFF;
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            commentListRecyclerViewModel.g.LJIJ = fragmentActivity;
            return commentListRecyclerViewModel;
        }
        CommentListModuleState commentListModuleState = new CommentListModuleState(CollectionsKt__CollectionsKt.emptyList());
        String str = this.LJI;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        commentListModuleState.LJIIIZ = str;
        CommentListRecyclerViewModel commentListRecyclerViewModel2 = new CommentListRecyclerViewModel(commentListModuleState);
        C1048340dHJ c1048340dHJLIZIZ = C1041290d5w.LIZIZ(this.LJFF);
        CommentListVMData commentListVMData = commentListRecyclerViewModel2.g;
        commentListVMData.LJIIIZ = c1048340dHJLIZIZ;
        commentListVMData.LJJI = this.LJ;
        if (Intrinsics.areEqual(this.LJI, "DEFAULT") && (c1047690dGG = this.LJII) != null) {
            commentListRecyclerViewModel2.ol1(c1047690dGG);
        }
        LifecycleOwner lifecycleOwner2 = this.LJ;
        if (lifecycleOwner2 == null) {
            lifecycleOwner2 = this.LJFF;
        }
        Intrinsics.checkNotNullParameter(lifecycleOwner2, "lifecycleOwner");
        StateViewModel.jl1(InterfaceC1043310d9C.class, commentListRecyclerViewModel2, lifecycleOwner2);
        StateViewModel.jl1(InterfaceC1044930dBo.class, commentListRecyclerViewModel2, lifecycleOwner2);
        StateViewModel.jl1(InterfaceC1047410dFo.class, commentListRecyclerViewModel2, lifecycleOwner2);
        if (!Intrinsics.areEqual(this.LJI, "COMMENT_REPLY_TREE")) {
            return commentListRecyclerViewModel2;
        }
        FragmentActivity fragmentActivity2 = this.LJFF;
        Intrinsics.checkNotNullParameter(fragmentActivity2, "fragmentActivity");
        commentListRecyclerViewModel2.g.LJIJ = fragmentActivity2;
        C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(this.LJFF);
        if (c1045850dDILIZIZ == null) {
            return commentListRecyclerViewModel2;
        }
        c1045850dDILIZIZ.d = commentListRecyclerViewModel2;
        return commentListRecyclerViewModel2;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        CommentListRecyclerViewModel viewModel = (CommentListRecyclerViewModel) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new CommentListRecyclerUiModule(viewModel, this.LJFF, this.LJ, this.LJI);
    }

    public C1044940dBp(Fragment fragment, FragmentActivity activity, String commentRegion, C1047690dGG c1047690dGG) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(commentRegion, "commentRegion");
        this.LJ = fragment;
        this.LJFF = activity;
        this.LJI = commentRegion;
        this.LJII = c1047690dGG;
    }
}
