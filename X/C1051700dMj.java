package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051700dMj {
    public final String LIZ;
    public final Comment LIZIZ;
    public final Aweme LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1051700dMj)) {
            return false;
        }
        C1051700dMj c1051700dMj = (C1051700dMj) obj;
        return Intrinsics.areEqual(this.LIZ, c1051700dMj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1051700dMj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1051700dMj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1051700dMj.LIZLLL) && Intrinsics.areEqual(this.LJ, c1051700dMj.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Comment comment = this.LIZIZ;
        int iHashCode2 = (iHashCode + (comment == null ? 0 : comment.hashCode())) * 31;
        Aweme aweme = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentProductMobParam(eventName=");
        sb.append(this.LIZ);
        sb.append(", comment=");
        sb.append(this.LIZIZ);
        sb.append(", aweme=");
        sb.append(this.LIZJ);
        sb.append(", productId=");
        sb.append(this.LIZLLL);
        sb.append(", productCommentId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1051700dMj(Comment comment, Aweme aweme, String eventName, String str, String str2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = comment;
        this.LIZJ = aweme;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
