package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032040cr1 {
    public final String LIZ;
    public final Comment LIZIZ;
    public final CommentRoot<?> LIZJ;
    public final VideoCommentPageParam LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1032040cr1)) {
            return false;
        }
        C1032040cr1 c1032040cr1 = (C1032040cr1) obj;
        return Intrinsics.areEqual(this.LIZ, c1032040cr1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1032040cr1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1032040cr1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1032040cr1.LIZLLL) && this.LJ == c1032040cr1.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        CommentRoot<?> commentRoot = this.LIZJ;
        int iHashCode2 = (iHashCode + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        VideoCommentPageParam videoCommentPageParam = this.LIZLLL;
        return ((iHashCode2 + (videoCommentPageParam != null ? videoCommentPageParam.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MergeItemTrackParam(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", comment=");
        sb.append(this.LIZIZ);
        sb.append(", commentRoot=");
        sb.append(this.LIZJ);
        sb.append(", videoCommentPageParam=");
        sb.append(this.LIZLLL);
        sb.append(", position=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1032040cr1(String str, Comment comment, CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam, int i) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZ = str;
        this.LIZIZ = comment;
        this.LIZJ = commentRoot;
        this.LIZLLL = videoCommentPageParam;
        this.LJ = i;
    }
}
