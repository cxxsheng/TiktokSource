package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045370dCW extends CommentChangeEvent {
    public final Comment LIZIZ;
    public final C1045200dCF LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045370dCW)) {
            return false;
        }
        C1045370dCW c1045370dCW = (C1045370dCW) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1045370dCW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1045370dCW.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZIZ.hashCode() * 31;
        C1045200dCF c1045200dCF = this.LIZJ;
        return iHashCode + (c1045200dCF == null ? 0 : c1045200dCF.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FirstLevelCommentDeleted(comment=");
        sb.append(this.LIZIZ);
        sb.append(", commentTreeNode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1045370dCW(Comment comment, C1045200dCF c1045200dCF) {
        super(null);
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZIZ = comment;
        this.LIZJ = c1045200dCF;
    }
}
