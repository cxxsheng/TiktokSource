package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045300dCP extends CommentChangeEvent {
    public final CommentItemList LIZIZ;
    public final List<C1045200dCF> LIZJ;

    public /* synthetic */ C1045300dCP() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045300dCP)) {
            return false;
        }
        C1045300dCP c1045300dCP = (C1045300dCP) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1045300dCP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1045300dCP.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZIZ.hashCode() * 31;
        List<C1045200dCF> list = this.LIZJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadMoreCommentsSuccess(commentItemList=");
        sb.append(this.LIZIZ);
        sb.append(", commentTreeNodes=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1045300dCP(CommentItemList commentItemList, List<C1045200dCF> list) {
        super(null);
        Intrinsics.checkNotNullParameter(commentItemList, "commentItemList");
        this.LIZIZ = commentItemList;
        this.LIZJ = list;
    }
}
