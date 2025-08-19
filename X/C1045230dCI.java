package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045230dCI extends CommentChangeEvent {
    public final String LIZIZ;
    public final CommentItemList LIZJ;
    public final List<Comment> LIZLLL;
    public final C1045200dCF LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045230dCI)) {
            return false;
        }
        C1045230dCI c1045230dCI = (C1045230dCI) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1045230dCI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1045230dCI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1045230dCI.LIZLLL) && Intrinsics.areEqual(this.LJ, c1045230dCI.LJ) && Intrinsics.areEqual(this.LJFF, c1045230dCI.LJFF) && Intrinsics.areEqual(this.LJI, c1045230dCI.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31;
        List<Comment> list = this.LIZLLL;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        C1045200dCF c1045200dCF = this.LJ;
        int iHashCode3 = (iHashCode2 + (c1045200dCF == null ? 0 : c1045200dCF.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshReplyCommentsSuccess(parentCommentCid=");
        sb.append(this.LIZIZ);
        sb.append(", commentItemList=");
        sb.append(this.LIZJ);
        sb.append(", commentList=");
        sb.append(this.LIZLLL);
        sb.append(", parentCommentNode=");
        sb.append(this.LJ);
        sb.append(", parentCommentText=");
        sb.append(this.LJFF);
        sb.append(", parentSortTags=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1045230dCI(String str, CommentItemList commentItemList, List list, String str2, String str3) {
        this(str, commentItemList, list, null, str2, str3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1045230dCI(String parentCommentCid, CommentItemList commentItemList, List<? extends Comment> list, C1045200dCF c1045200dCF, String str, String str2) {
        super(null);
        Intrinsics.checkNotNullParameter(parentCommentCid, "parentCommentCid");
        Intrinsics.checkNotNullParameter(commentItemList, "commentItemList");
        this.LIZIZ = parentCommentCid;
        this.LIZJ = commentItemList;
        this.LIZLLL = list;
        this.LJ = c1045200dCF;
        this.LJFF = str;
        this.LJI = str2;
    }
}
