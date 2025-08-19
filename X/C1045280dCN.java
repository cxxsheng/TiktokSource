package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045280dCN extends CommentChangeEvent {
    public final List<Comment> LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045280dCN)) {
            return false;
        }
        C1045280dCN c1045280dCN = (C1045280dCN) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1045280dCN.LIZIZ) && this.LIZJ == c1045280dCN.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1045280dCN.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZIZ.hashCode() * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppendOldStyleComments(comments=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", needHintCid=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1045280dCN(List<? extends Comment> comments, boolean z, String str) {
        super(null);
        Intrinsics.checkNotNullParameter(comments, "comments");
        this.LIZIZ = comments;
        this.LIZJ = z;
        this.LIZLLL = str;
    }
}
