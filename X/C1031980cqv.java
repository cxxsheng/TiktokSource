package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031980cqv {
    public final String LIZ;
    public final CommentRoot<?> LIZIZ;
    public final Comment LIZJ = null;
    public final String LIZLLL = null;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1031980cqv)) {
            return false;
        }
        C1031980cqv c1031980cqv = (C1031980cqv) obj;
        return Intrinsics.areEqual(this.LIZ, c1031980cqv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1031980cqv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1031980cqv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1031980cqv.LIZLLL) && Intrinsics.areEqual(this.LJ, c1031980cqv.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CommentRoot<?> commentRoot = this.LIZIZ;
        int iHashCode2 = (iHashCode + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        Comment comment = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (comment == null ? 0 : comment.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentMultipleImagesMobParam(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", group=");
        sb.append(this.LIZIZ);
        sb.append(", comment=");
        sb.append(this.LIZJ);
        sb.append(", slideMethod=");
        sb.append(this.LIZLLL);
        sb.append(", page=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1031980cqv(String str, CommentRoot commentRoot, String str2) {
        this.LIZ = str;
        this.LIZIZ = commentRoot;
        this.LJ = str2;
    }
}
