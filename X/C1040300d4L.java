package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d4L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040300d4L {
    public final CommentRoot<?> LIZ;
    public final VideoCommentPageParam LIZIZ;
    public final AbstractC1040350d4Q<?> LIZJ;
    public final ICommentItem LIZLLL;
    public final StateViewModel<?> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1040300d4L)) {
            return false;
        }
        C1040300d4L c1040300d4L = (C1040300d4L) obj;
        return Intrinsics.areEqual(this.LIZ, c1040300d4L.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1040300d4L.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1040300d4L.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1040300d4L.LIZLLL) && Intrinsics.areEqual(this.LJ, c1040300d4L.LJ);
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (commentRoot == null ? 0 : commentRoot.hashCode()) * 31;
        VideoCommentPageParam videoCommentPageParam = this.LIZIZ;
        int iHashCode2 = (iHashCode + (videoCommentPageParam == null ? 0 : videoCommentPageParam.hashCode())) * 31;
        AbstractC1040350d4Q<?> abstractC1040350d4Q = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (abstractC1040350d4Q == null ? 0 : abstractC1040350d4Q.hashCode())) * 31;
        ICommentItem iCommentItem = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (iCommentItem == null ? 0 : iCommentItem.hashCode())) * 31;
        StateViewModel<?> stateViewModel = this.LJ;
        return iHashCode4 + (stateViewModel != null ? stateViewModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractiveViewModelParams(commentRoot=");
        sb.append(this.LIZ);
        sb.append(", pageParam=");
        sb.append(this.LIZIZ);
        sb.append(", component=");
        sb.append(this.LIZJ);
        sb.append(", commentItem=");
        sb.append(this.LIZLLL);
        sb.append(", viewModel=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1040300d4L(CommentRoot commentRoot, VideoCommentPageParam videoCommentPageParam, AbstractC1040350d4Q abstractC1040350d4Q, CommentItemViewState commentItemViewState, StateViewModel stateViewModel) {
        this.LIZ = commentRoot;
        this.LIZIZ = videoCommentPageParam;
        this.LIZJ = abstractC1040350d4Q;
        this.LIZLLL = commentItemViewState;
        this.LJ = stateViewModel;
    }
}
