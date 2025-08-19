package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045390dCY extends AbstractC1045550dCo {
    public final Comment LIZIZ;
    public final boolean LIZJ = true;
    public final boolean LIZLLL = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045390dCY)) {
            return false;
        }
        C1045390dCY c1045390dCY = (C1045390dCY) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1045390dCY.LIZIZ) && this.LIZJ == c1045390dCY.LIZJ && this.LIZLLL == c1045390dCY.LIZLLL;
    }

    public final int hashCode() {
        Comment comment = this.LIZIZ;
        return ((((comment == null ? 0 : comment.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddReplyTreeFirstData(comment=");
        sb.append(this.LIZIZ);
        sb.append(", isNeedAllReply=");
        sb.append(this.LIZJ);
        sb.append(", isFirst=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1045390dCY(Comment comment) {
        this.LIZIZ = comment;
    }
}
