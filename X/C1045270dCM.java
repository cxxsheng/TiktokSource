package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045270dCM extends CommentChangeEvent {
    public final CommentItemList LIZIZ;
    public final List<Comment> LIZJ;
    public final List<C1045200dCF> LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045270dCM)) {
            return false;
        }
        C1045270dCM c1045270dCM = (C1045270dCM) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1045270dCM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1045270dCM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1045270dCM.LIZLLL) && this.LJ == c1045270dCM.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZIZ.hashCode() * 31;
        List<Comment> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<C1045200dCF> list2 = this.LIZLLL;
        return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshCommentsSuccess(commentItemList=");
        sb.append(this.LIZIZ);
        sb.append(", commentList=");
        sb.append(this.LIZJ);
        sb.append(", commentTreeNodes=");
        sb.append(this.LIZLLL);
        sb.append(", isChunkRequest=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1045270dCM(int i, CommentItemList commentItemList, List list, boolean z) {
        this(commentItemList, (List<? extends Comment>) list, (List<C1045200dCF>) null, (i & 8) != 0 ? false : z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1045270dCM(CommentItemList commentItemList, List<? extends Comment> list, List<C1045200dCF> list2, boolean z) {
        super(null);
        Intrinsics.checkNotNullParameter(commentItemList, "commentItemList");
        this.LIZIZ = commentItemList;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = z;
    }
}
