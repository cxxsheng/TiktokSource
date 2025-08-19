package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cwH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035300cwH implements InterfaceC374110Ees {
    public final Comment LIZ;
    public final CommentRoot<?> LIZIZ;
    public final VideoCommentPageParam LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1035300cwH)) {
            return false;
        }
        C1035300cwH c1035300cwH = (C1035300cwH) obj;
        return Intrinsics.areEqual(this.LIZ, c1035300cwH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1035300cwH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1035300cwH.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        CommentRoot<?> commentRoot = this.LIZIZ;
        int iHashCode2 = (iHashCode + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        VideoCommentPageParam videoCommentPageParam = this.LIZJ;
        return iHashCode2 + (videoCommentPageParam != null ? videoCommentPageParam.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentHeaderViewState(comment=");
        sb.append(this.LIZ);
        sb.append(", commentRoot=");
        sb.append(this.LIZIZ);
        sb.append(", pageParam=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1035300cwH(Comment comment, CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZ = comment;
        this.LIZIZ = commentRoot;
        this.LIZJ = videoCommentPageParam;
    }
}
