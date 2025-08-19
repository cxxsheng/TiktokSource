package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054640dRT {
    public final String LIZ;
    public final CommentRoot<?> LIZIZ;
    public final Comment LIZJ;
    public final VideoCommentPageParam LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final HashMap<String, Object> LJI;
    public final String LJII;

    public C1054640dRT() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054640dRT)) {
            return false;
        }
        C1054640dRT c1054640dRT = (C1054640dRT) obj;
        return Intrinsics.areEqual(this.LIZ, c1054640dRT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1054640dRT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1054640dRT.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1054640dRT.LIZLLL) && Intrinsics.areEqual(this.LJ, c1054640dRT.LJ) && this.LJFF == c1054640dRT.LJFF && Intrinsics.areEqual(this.LJI, c1054640dRT.LJI) && Intrinsics.areEqual(this.LJII, c1054640dRT.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CommentRoot<?> commentRoot = this.LIZIZ;
        int iHashCode2 = (iHashCode + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        Comment comment = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (comment == null ? 0 : comment.hashCode())) * 31;
        VideoCommentPageParam videoCommentPageParam = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (videoCommentPageParam == null ? 0 : videoCommentPageParam.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        HashMap<String, Object> map = this.LJI;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.LJII;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CancelDiggMobParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", commentRoot=");
        sb.append(this.LIZIZ);
        sb.append(", comment=");
        sb.append(this.LIZJ);
        sb.append(", pageParam=");
        sb.append(this.LIZLLL);
        sb.append(", enterMethod=");
        sb.append(this.LJ);
        sb.append(", isCommentFeed=");
        sb.append(this.LJFF);
        sb.append(", mobExtra=");
        sb.append(this.LJI);
        sb.append(", reviewId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1054640dRT(String str, CommentRoot commentRoot, Comment comment, VideoCommentPageParam videoCommentPageParam, String str2, boolean z, HashMap map, String str3, int i) {
        videoCommentPageParam = (i & 8) != 0 ? null : videoCommentPageParam;
        str2 = (i & 16) != 0 ? null : str2;
        z = (i & 32) != 0 ? false : z;
        map = (i & 64) != 0 ? null : map;
        str3 = (i & 128) != 0 ? null : str3;
        this.LIZ = str;
        this.LIZIZ = commentRoot;
        this.LIZJ = comment;
        this.LIZLLL = videoCommentPageParam;
        this.LJ = str2;
        this.LJFF = z;
        this.LJI = map;
        this.LJII = str3;
    }
}
