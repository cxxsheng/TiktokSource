package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054600dRP {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Comment LIZLLL;
    public final Aweme LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final InterfaceC1051350dMA LJIIL;
    public final Map<String, String> LJIILIIL;
    public final CommentRoot<?> LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054600dRP)) {
            return false;
        }
        C1054600dRP c1054600dRP = (C1054600dRP) obj;
        return Intrinsics.areEqual(this.LIZ, c1054600dRP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1054600dRP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1054600dRP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1054600dRP.LIZLLL) && Intrinsics.areEqual(this.LJ, c1054600dRP.LJ) && Intrinsics.areEqual(this.LJFF, c1054600dRP.LJFF) && Intrinsics.areEqual(this.LJI, c1054600dRP.LJI) && this.LJII == c1054600dRP.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1054600dRP.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1054600dRP.LJIIIZ) && this.LJIIJ == c1054600dRP.LJIIJ && this.LJIIJJI == c1054600dRP.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1054600dRP.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1054600dRP.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1054600dRP.LJIILJJIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Comment comment = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (comment == null ? 0 : comment.hashCode())) * 31;
        Aweme aweme = this.LJ;
        int iHashCode5 = (iHashCode4 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode7 = (((iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.LJII) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode9 = (((((iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        InterfaceC1051350dMA interfaceC1051350dMA = this.LJIIL;
        int iHashCode10 = (iHashCode9 + (interfaceC1051350dMA == null ? 0 : interfaceC1051350dMA.hashCode())) * 31;
        Map<String, String> map = this.LJIILIIL;
        int iHashCode11 = (iHashCode10 + (map == null ? 0 : map.hashCode())) * 31;
        CommentRoot<?> commentRoot = this.LJIILJJIL;
        return iHashCode11 + (commentRoot != null ? commentRoot.hashCode() : 0);
    }

    public final String toString() {
        return "CopyCommentMobParams(enterFrom=" + this.LIZ + ", toUserId=" + this.LIZIZ + ", commentId=" + this.LIZJ + ", comment=" + this.LIZLLL + ", aweme=" + this.LJ + ", isForLongComment=" + this.LJFF + ", containAudio=" + this.LJI + ", containLivePhoto=" + this.LJII + ", sortTags=" + this.LJIIIIZZ + ", parentSortTags=" + this.LJIIIZ + ", isAiComment=" + this.LJIIJ + ", isReplyAiComment=" + this.LJIIJJI + ", cmtTrackNode=" + this.LJIIL + ", extraMobParams=" + this.LJIILIIL + ", commentRoot=" + this.LJIILJJIL + ')';
    }

    public C1054600dRP(String str, String str2, String str3, Comment comment, Aweme aweme, Integer num, Integer num2, int i, String str4, String str5, boolean z, boolean z2, InterfaceC1051350dMA interfaceC1051350dMA, Map<String, String> map, CommentRoot<?> commentRoot) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = comment;
        this.LJ = aweme;
        this.LJFF = num;
        this.LJI = num2;
        this.LJII = i;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = z;
        this.LJIIJJI = z2;
        this.LJIIL = interfaceC1051350dMA;
        this.LJIILIIL = map;
        this.LJIILJJIL = commentRoot;
    }
}
