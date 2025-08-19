package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dND, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052000dND implements C03AE {
    public final User LIZ;
    public final Comment LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final VideoCommentPageParam LJ;
    public final CommentRoot<?> LJFF;
    public final FragmentActivity LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1052000dND)) {
            return false;
        }
        C1052000dND c1052000dND = (C1052000dND) obj;
        return Intrinsics.areEqual(this.LIZ, c1052000dND.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1052000dND.LIZIZ) && this.LIZJ == c1052000dND.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1052000dND.LIZLLL) && Intrinsics.areEqual(this.LJ, c1052000dND.LJ) && Intrinsics.areEqual(this.LJFF, c1052000dND.LJFF) && Intrinsics.areEqual(this.LJI, c1052000dND.LJI);
    }

    public final int hashCode() {
        User user = this.LIZ;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        Comment comment = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (comment == null ? 0 : comment.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        VideoCommentPageParam videoCommentPageParam = this.LJ;
        int iHashCode4 = (iHashCode3 + (videoCommentPageParam == null ? 0 : videoCommentPageParam.hashCode())) * 31;
        CommentRoot<?> commentRoot = this.LJFF;
        int iHashCode5 = (iHashCode4 + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        FragmentActivity fragmentActivity = this.LJI;
        return iHashCode5 + (fragmentActivity != null ? fragmentActivity.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentAvatarRouteContext(user=");
        sb.append(this.LIZ);
        sb.append(", comment=");
        sb.append(this.LIZIZ);
        sb.append(", isClickAvatar=");
        sb.append(this.LIZJ);
        sb.append(", enterMethod=");
        sb.append(this.LIZLLL);
        sb.append(", pageParams=");
        sb.append(this.LJ);
        sb.append(", commentRoot=");
        sb.append(this.LJFF);
        sb.append(", activity=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1052000dND(User user, Comment comment, boolean z, String str, VideoCommentPageParam videoCommentPageParam, CommentRoot<?> commentRoot, FragmentActivity fragmentActivity) {
        this.LIZ = user;
        this.LIZIZ = comment;
        this.LIZJ = z;
        this.LIZLLL = str;
        this.LJ = videoCommentPageParam;
        this.LJFF = commentRoot;
        this.LJI = fragmentActivity;
    }
}
