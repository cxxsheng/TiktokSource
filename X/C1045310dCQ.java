package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045310dCQ extends CommentChangeEvent {
    public final CommentItemList LIZIZ;
    public final List<Comment> LIZJ;
    public final boolean LIZLLL;
    public final List<C1045200dCF> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045310dCQ)) {
            return false;
        }
        C1045310dCQ c1045310dCQ = (C1045310dCQ) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1045310dCQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1045310dCQ.LIZJ) && this.LIZLLL == c1045310dCQ.LIZLLL && Intrinsics.areEqual(this.LJ, c1045310dCQ.LJ);
    }

    public final int hashCode() {
        CommentItemList commentItemList = this.LIZIZ;
        int iHashCode = (commentItemList == null ? 0 : commentItemList.hashCode()) * 31;
        List<Comment> list = this.LIZJ;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        List<C1045200dCF> list2 = this.LJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddReplyTreeComments(commentItemList=");
        sb.append(this.LIZIZ);
        sb.append(", commentList=");
        sb.append(this.LIZJ);
        sb.append(", loadMore=");
        sb.append(this.LIZLLL);
        sb.append(", commentTreeNodes=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1045310dCQ(int i, CommentItemList commentItemList, List list, boolean z) {
        this(commentItemList, list, (List) null, (i & 4) != 0 ? false : z);
    }

    public C1045310dCQ(CommentItemList commentItemList, List list, List list2, boolean z) {
        super(null);
        this.LIZIZ = commentItemList;
        this.LIZJ = list;
        this.LIZLLL = z;
        this.LJ = list2;
    }
}
