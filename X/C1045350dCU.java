package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045350dCU {
    public final CommentListRecyclerViewModel LIZ;
    public Long LIZIZ;
    public Boolean LIZJ;
    public Boolean LIZLLL;

    public C1045350dCU(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CommentListModuleState commentListModuleState = new CommentListModuleState(CollectionsKt__CollectionsKt.emptyList());
        commentListModuleState.LJIIIZ = "COMMENT_MANAGER";
        CommentListRecyclerViewModel commentListRecyclerViewModel = new CommentListRecyclerViewModel(commentListModuleState);
        commentListRecyclerViewModel.g.LJIJ = activity;
        commentListRecyclerViewModel.Zi0(activity, null);
        commentListRecyclerViewModel.initAction();
        this.LIZ = commentListRecyclerViewModel;
        this.LIZIZ = 0L;
        Boolean bool = Boolean.FALSE;
        this.LIZJ = bool;
        this.LIZLLL = bool;
    }
}
