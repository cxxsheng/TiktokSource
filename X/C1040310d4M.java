package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d4M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040310d4M {
    public Comment LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1040310d4M)) {
            return false;
        }
        C1040310d4M c1040310d4M = (C1040310d4M) obj;
        return Intrinsics.areEqual(this.LIZ, c1040310d4M.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1040310d4M.LIZIZ) && this.LIZJ == c1040310d4M.LIZJ && this.LIZLLL == c1040310d4M.LIZLLL && this.LJ == c1040310d4M.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentDiggParams(comment=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(", isCommentFeed=");
        sb.append(this.LIZJ);
        sb.append(", diggType=");
        sb.append(this.LIZLLL);
        sb.append(", isFakeAction=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1040310d4M(Comment comment, int i, int i2) {
        this(comment, null, false, (i2 & 8) != 0 ? -1 : i, false);
    }

    public C1040310d4M(Comment comment, String str, boolean z, int i, boolean z2) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZ = comment;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = z2;
    }
}
