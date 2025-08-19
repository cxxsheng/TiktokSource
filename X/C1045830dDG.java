package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dDG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045830dDG implements InterfaceC1045840dDH {
    public final CommentGuideInfo LIZ;
    public final Comment LIZIZ;
    public final List<? extends ICommentItem> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045830dDG)) {
            return false;
        }
        C1045830dDG c1045830dDG = (C1045830dDG) obj;
        return Intrinsics.areEqual(this.LIZ, c1045830dDG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1045830dDG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1045830dDG.LIZJ);
    }

    public final int hashCode() {
        CommentGuideInfo commentGuideInfo = this.LIZ;
        int iHashCode = (commentGuideInfo == null ? 0 : commentGuideInfo.hashCode()) * 31;
        Comment comment = this.LIZIZ;
        int iHashCode2 = (iHashCode + (comment == null ? 0 : comment.hashCode())) * 31;
        List<? extends ICommentItem> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteCmtTipsGuideData(info=");
        sb.append(this.LIZ);
        sb.append(", comment=");
        sb.append(this.LIZIZ);
        sb.append(", commentList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1045830dDG() {
        this(null, null, null);
    }

    public C1045830dDG(CommentGuideInfo commentGuideInfo, Comment comment, List<? extends ICommentItem> list) {
        this.LIZ = commentGuideInfo;
        this.LIZIZ = comment;
        this.LIZJ = list;
    }
}
