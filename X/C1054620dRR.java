package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054620dRR {
    public final VideoCommentPageParam LIZ;
    public final String LIZIZ;
    public final CommentRoot<?> LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final User LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;
    public final FeedLiveShareParams LJIIIZ;
    public final Comment LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final boolean LJIILJJIL;
    public final String LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054620dRR)) {
            return false;
        }
        C1054620dRR c1054620dRR = (C1054620dRR) obj;
        return Intrinsics.areEqual(this.LIZ, c1054620dRR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1054620dRR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1054620dRR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1054620dRR.LIZLLL) && this.LJ == c1054620dRR.LJ && Intrinsics.areEqual(this.LJFF, c1054620dRR.LJFF) && Intrinsics.areEqual(this.LJI, c1054620dRR.LJI) && this.LJII == c1054620dRR.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1054620dRR.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1054620dRR.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1054620dRR.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1054620dRR.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1054620dRR.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1054620dRR.LJIILIIL) && this.LJIILJJIL == c1054620dRR.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c1054620dRR.LJIILL);
    }

    public final int hashCode() {
        VideoCommentPageParam videoCommentPageParam = this.LIZ;
        int iHashCode = (videoCommentPageParam == null ? 0 : videoCommentPageParam.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CommentRoot<?> commentRoot = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        User user = this.LJI;
        int iHashCode6 = (((iHashCode5 + (user == null ? 0 : user.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        FeedLiveShareParams feedLiveShareParams = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (feedLiveShareParams == null ? 0 : feedLiveShareParams.hashCode())) * 31;
        Comment comment = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (comment == null ? 0 : comment.hashCode())) * 31;
        String str5 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILIIL;
        int iHashCode12 = (((iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31;
        String str8 = this.LJIILL;
        return iHashCode12 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "LikeCommentResultMobParams(mPageParam=" + this.LIZ + ", enterFrom=" + this.LIZIZ + ", commentRoot=" + this.LIZJ + ", commentId=" + this.LIZLLL + ", isSuccess=" + this.LJ + ", pageType=" + this.LJFF + ", commentUser=" + this.LJI + ", isHotPlayer=" + this.LJII + ", fromGroupId=" + this.LJIIIIZZ + ", feedLiveShareParams=" + this.LJIIIZ + ", comment=" + this.LJIIJ + ", panelType=" + this.LJIIJJI + ", commentBoardTabName=" + this.LJIIL + ", enterMethod=" + this.LJIILIIL + ", isCommentFeed=" + this.LJIILJJIL + ", btmPageId=" + this.LJIILL + ')';
    }

    public /* synthetic */ C1054620dRR(VideoCommentPageParam videoCommentPageParam, String str, CommentRoot commentRoot, String str2, boolean z, User user, boolean z2, String str3, FeedLiveShareParams feedLiveShareParams, Comment comment, String str4, String str5, String str6, boolean z3) {
        this(videoCommentPageParam, str, commentRoot, str2, z, user, z2, str3, feedLiveShareParams, comment, str4, str5, str6, z3, null);
    }

    public C1054620dRR(VideoCommentPageParam videoCommentPageParam, String str, CommentRoot commentRoot, String str2, boolean z, User user, boolean z2, String str3, FeedLiveShareParams feedLiveShareParams, Comment comment, String str4, String str5, String str6, boolean z3, String str7) {
        this.LIZ = videoCommentPageParam;
        this.LIZIZ = str;
        this.LIZJ = commentRoot;
        this.LIZLLL = str2;
        this.LJ = z;
        this.LJFF = "list";
        this.LJI = user;
        this.LJII = z2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = feedLiveShareParams;
        this.LJIIJ = comment;
        this.LJIIJJI = str4;
        this.LJIIL = str5;
        this.LJIILIIL = str6;
        this.LJIILJJIL = z3;
        this.LJIILL = str7;
    }
}
