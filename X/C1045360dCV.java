package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045360dCV extends CommentChangeEvent {
    public final Comment LIZIZ;
    public final C1045200dCF LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045360dCV)) {
            return false;
        }
        C1045360dCV c1045360dCV = (C1045360dCV) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1045360dCV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1045360dCV.LIZJ) && this.LIZLLL == c1045360dCV.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZIZ.hashCode() * 31;
        C1045200dCF c1045200dCF = this.LIZJ;
        return ((iHashCode + (c1045200dCF == null ? 0 : c1045200dCF.hashCode())) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyCommentDeleted(comment=");
        sb.append(this.LIZIZ);
        sb.append(", commentTreeNode=");
        sb.append(this.LIZJ);
        sb.append(", replyIndex=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1045360dCV(Comment comment, C1045200dCF c1045200dCF, int i) {
        super(null);
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZIZ = comment;
        this.LIZJ = c1045200dCF;
        this.LIZLLL = i;
    }
}
