package X;

import com.ss.android.ugc.aweme.comment.param.NotLoginParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dU0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056210dU0 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;
    public final String LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final FeedLiveShareParams LJIILL;
    public final String LJIILLIIL;
    public final int LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final String LJIJJ;
    public final String LJIJJLI;
    public final boolean LJIL;
    public final double LJJ;
    public final String LJJI;
    public final boolean LJJIFFI;
    public final boolean LJJII;
    public final boolean LJJIII;
    public final String LJJIIJ;
    public final Aweme LJJIIJZLJL;
    public final NotLoginParam LJJIIZ;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1056210dU0() {
        int i = UserPublishActiveness.INVALID_VALUE;
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1056210dU0)) {
            return false;
        }
        C1056210dU0 c1056210dU0 = (C1056210dU0) obj;
        return Intrinsics.areEqual(this.LIZ, c1056210dU0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1056210dU0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1056210dU0.LIZJ) && this.LIZLLL == c1056210dU0.LIZLLL && Intrinsics.areEqual(this.LJ, c1056210dU0.LJ) && Intrinsics.areEqual(this.LJFF, c1056210dU0.LJFF) && Intrinsics.areEqual(this.LJI, c1056210dU0.LJI) && Intrinsics.areEqual(this.LJII, c1056210dU0.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1056210dU0.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1056210dU0.LJIIIZ) && this.LJIIJ == c1056210dU0.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1056210dU0.LJIIJJI) && this.LJIIL == c1056210dU0.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1056210dU0.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1056210dU0.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1056210dU0.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1056210dU0.LJIILLIIL) && this.LJIIZILJ == c1056210dU0.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c1056210dU0.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1056210dU0.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1056210dU0.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1056210dU0.LJIJJLI) && this.LJIL == c1056210dU0.LJIL && Double.compare(this.LJJ, c1056210dU0.LJJ) == 0 && Intrinsics.areEqual(this.LJJI, c1056210dU0.LJJI) && this.LJJIFFI == c1056210dU0.LJJIFFI && this.LJJII == c1056210dU0.LJJII && this.LJJIII == c1056210dU0.LJJIII && Intrinsics.areEqual(this.LJJIIJ, c1056210dU0.LJJIIJ) && Intrinsics.areEqual(this.LJJIIJZLJL, c1056210dU0.LJJIIJZLJL) && Intrinsics.areEqual(this.LJJIIZ, c1056210dU0.LJJIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        String str7 = this.LJIIJJI;
        int iHashCode8 = (((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        String str8 = this.LJIILIIL;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILJJIL;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        FeedLiveShareParams feedLiveShareParams = this.LJIILL;
        int iHashCode11 = (iHashCode10 + (feedLiveShareParams == null ? 0 : feedLiveShareParams.hashCode())) * 31;
        String str10 = this.LJIILLIIL;
        int iHashCode12 = (((iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.LJIIZILJ) * 31;
        String str11 = this.LJIJ;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIJI;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIJJ;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.LJIJJLI;
        int iHashCode16 = (((iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31) + (this.LJIL ? 1231 : 1237)) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LJJ);
        int i = (iHashCode16 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        String str15 = this.LJJI;
        int iHashCode17 = (((((((i + (str15 == null ? 0 : str15.hashCode())) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31) + (this.LJJII ? 1231 : 1237)) * 31) + (this.LJJIII ? 1231 : 1237)) * 31;
        String str16 = this.LJJIIJ;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Aweme aweme = this.LJJIIJZLJL;
        int iHashCode19 = (iHashCode18 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        NotLoginParam notLoginParam = this.LJJIIZ;
        return iHashCode19 + (notLoginParam != null ? notLoginParam.hashCode() : 0);
    }

    public final String toString() {
        return "BravoCommentData(poiFTaskName=" + this.LIZ + ", poiFTaskToken=" + this.LIZIZ + ", poiFSceneType=" + this.LIZJ + ", nearbySubEnterFrom=" + this.LIZLLL + ", creationId=" + this.LJ + ", fromGroupId=" + this.LJFF + ", previousPage=" + this.LJI + ", previousPagePosition=" + this.LJII + ", enterCommentMethod=" + this.LJIIIIZZ + ", tabName=" + this.LJIIIZ + ", atVideo=" + this.LJIIJ + ", scene=" + this.LJIIJJI + ", isMyProfile=" + this.LJIIL + ", logPb=" + this.LJIILIIL + ", creativeId=" + this.LJIILJJIL + ", feedLiveShareParams=" + this.LJIILL + ", requestId=" + this.LJIILLIIL + ", awemeType=" + this.LJIIZILJ + ", enterMethod=" + this.LJIJ + ", searchId=" + this.LJIJI + ", searchResultId=" + this.LJIJJ + ", searchParams=" + this.LJIJJLI + ", isFirstPlayCompleted=" + this.LJIL + ", currentPlayDuration=" + this.LJJ + ", labelTracking=" + this.LJJI + ", isCommentFromMe=" + this.LJJIFFI + ", isFanNumFiveThousands=" + this.LJJII + ", isFirstOpenByAuto=" + this.LJJIII + ", uriStr=" + this.LJJIIJ + ", innerAweme=" + this.LJJIIJZLJL + ", notLoginParam=" + this.LJJIIZ + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1056210dU0(String str, FeedLiveShareParams feedLiveShareParams, String str2, int i, String str3, String str4, String str5, String str6, int i2) {
        String str7;
        String str8;
        String str9;
        String str10 = str6;
        String str11 = str5;
        String str12 = str4;
        String str13 = str3;
        int i3 = i;
        String str14 = str2;
        FeedLiveShareParams feedLiveShareParams2 = feedLiveShareParams;
        String str15 = str;
        if ((i2 & 1) != 0) {
            str7 = "";
        } else {
            str7 = null;
        }
        if ((i2 & 2) != 0) {
            str8 = "";
        } else {
            str8 = null;
        }
        if ((i2 & 4) != 0) {
            str9 = "";
        } else {
            str9 = null;
        }
        this(str7, str8, str9, 0, null, null, (i2 & 64) != 0 ? null : str15, null, null, null, false, (i2 & 2048) == 0 ? null : "", false, null, null, (32768 & i2) != 0 ? null : feedLiveShareParams2, (65536 & i2) != 0 ? null : str14, (131072 & i2) != 0 ? -1 : i3, (262144 & i2) != 0 ? null : str13, (524288 & i2) != 0 ? null : str12, (1048576 & i2) != 0 ? null : str11, (i2 & 2097152) != 0 ? null : str10, false, 0.0d, null, false, false, false, null, null, null);
    }

    public C1056210dU0(String poiFTaskName, String poiFTaskToken, String poiFSceneType, int i, String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, boolean z2, String str8, String str9, FeedLiveShareParams feedLiveShareParams, String str10, int i2, String str11, String str12, String str13, String str14, boolean z3, double d, String str15, boolean z4, boolean z5, boolean z6, String str16, Aweme aweme, NotLoginParam notLoginParam) {
        Intrinsics.checkNotNullParameter(poiFTaskName, "poiFTaskName");
        Intrinsics.checkNotNullParameter(poiFTaskToken, "poiFTaskToken");
        Intrinsics.checkNotNullParameter(poiFSceneType, "poiFSceneType");
        this.LIZ = poiFTaskName;
        this.LIZIZ = poiFTaskToken;
        this.LIZJ = poiFSceneType;
        this.LIZLLL = i;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = z;
        this.LJIIJJI = str7;
        this.LJIIL = z2;
        this.LJIILIIL = str8;
        this.LJIILJJIL = str9;
        this.LJIILL = feedLiveShareParams;
        this.LJIILLIIL = str10;
        this.LJIIZILJ = i2;
        this.LJIJ = str11;
        this.LJIJI = str12;
        this.LJIJJ = str13;
        this.LJIJJLI = str14;
        this.LJIL = z3;
        this.LJJ = d;
        this.LJJI = str15;
        this.LJJIFFI = z4;
        this.LJJII = z5;
        this.LJJIII = z6;
        this.LJJIIJ = str16;
        this.LJJIIJZLJL = aweme;
        this.LJJIIZ = notLoginParam;
    }
}
