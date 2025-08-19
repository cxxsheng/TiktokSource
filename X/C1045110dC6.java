package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dC6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045110dC6 extends CommentChangeEvent {
    public final Comment LIZIZ;
    public final CommentGuideInfo LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045110dC6)) {
            return false;
        }
        C1045110dC6 c1045110dC6 = (C1045110dC6) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1045110dC6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1045110dC6.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZIZ.hashCode() * 31;
        CommentGuideInfo commentGuideInfo = this.LIZJ;
        return iHashCode + (commentGuideInfo == null ? 0 : commentGuideInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteAnyLevelComment(comment=");
        sb.append(this.LIZIZ);
        sb.append(", info=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1045110dC6(Comment comment, CommentGuideInfo commentGuideInfo) {
        super(null);
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZIZ = comment;
        this.LIZJ = commentGuideInfo;
    }
}
