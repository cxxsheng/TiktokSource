package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052990dOo {
    public final String LIZ;
    public final CommentRoot<?> LIZIZ;
    public final Comment LIZJ;
    public final String LIZLLL = "long_press";
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1052990dOo)) {
            return false;
        }
        C1052990dOo c1052990dOo = (C1052990dOo) obj;
        return Intrinsics.areEqual(this.LIZ, c1052990dOo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1052990dOo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1052990dOo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1052990dOo.LIZLLL) && Intrinsics.areEqual(this.LJ, c1052990dOo.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CommentRoot<?> commentRoot = this.LIZIZ;
        int iHashCode2 = (iHashCode + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        Comment comment = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (comment == null ? 0 : comment.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        Boolean bool = this.LJ;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveImageCommentMobParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", group=");
        sb.append(this.LIZIZ);
        sb.append(", comment=");
        sb.append(this.LIZJ);
        sb.append(", iconPosition=");
        sb.append(this.LIZLLL);
        sb.append(", inFlow=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1052990dOo(String str, CommentRoot commentRoot, Comment comment, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = commentRoot;
        this.LIZJ = comment;
        this.LJ = bool;
    }
}
