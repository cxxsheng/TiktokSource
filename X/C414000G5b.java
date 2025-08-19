package X;

import com.bytedance.ies.ugc.aweme.learning.model.CardType;
import com.bytedance.ies.ugc.aweme.learning.model.LearnFeedCommonCardStruct;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.CommentStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414000G5b {

    @SerializedName("aweme")
    public Aweme LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("recommend_reason")
    public C414020G5d LIZJ;

    @SerializedName("is_related_video")
    public boolean LIZLLL;

    @SerializedName("activity_card")
    public C414010G5c LJ;

    @SerializedName("type")
    public int LJFF;

    @SerializedName("is_user_interested_tag")
    public boolean LJI;

    @SerializedName("sort_info")
    public C0G5Z LJII;

    @SerializedName("chosen_cover_url")
    public String LJIIIIZZ;

    @SerializedName("recommand_desc")
    public String LJIIIZ;
    public final int LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;

    @SerializedName("card_type")
    public int LJIILIIL;

    @SerializedName("comment_list")
    public List<CommentStruct> LJIILJJIL;

    @SerializedName("common_card")
    public LearnFeedCommonCardStruct LJIILL;

    public C414000G5b() {
        this(null, null, null, false, null, 0, false, null, null, null, 0, false, false, 0, null, null, 65535, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C414000G5b)) {
            return false;
        }
        C414000G5b c414000G5b = (C414000G5b) obj;
        return Intrinsics.areEqual(this.LIZ, c414000G5b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c414000G5b.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c414000G5b.LIZJ) && this.LIZLLL == c414000G5b.LIZLLL && Intrinsics.areEqual(this.LJ, c414000G5b.LJ) && this.LJFF == c414000G5b.LJFF && this.LJI == c414000G5b.LJI && Intrinsics.areEqual(this.LJII, c414000G5b.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c414000G5b.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c414000G5b.LJIIIZ) && this.LJIIJ == c414000G5b.LJIIJ && this.LJIIJJI == c414000G5b.LJIIJJI && this.LJIIL == c414000G5b.LJIIL && this.LJIILIIL == c414000G5b.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c414000G5b.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c414000G5b.LJIILL);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C414020G5d c414020G5d = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (c414020G5d == null ? 0 : c414020G5d.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        C414010G5c c414010G5c = this.LJ;
        int iHashCode4 = (((((iHashCode3 + (c414010G5c == null ? 0 : c414010G5c.hashCode())) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        C0G5Z c0g5z = this.LJII;
        int iHashCode5 = (iHashCode4 + (c0g5z == null ? 0 : c0g5z.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode7 = (((((((((iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJIIJ) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + this.LJIILIIL) * 31;
        List<CommentStruct> list = this.LJIILJJIL;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        LearnFeedCommonCardStruct learnFeedCommonCardStruct = this.LJIILL;
        return iHashCode8 + (learnFeedCommonCardStruct != null ? learnFeedCommonCardStruct.hashCode() : 0);
    }

    public final String toString() {
        return "FeedLearningData(aweme=" + this.LIZ + ", title=" + this.LIZIZ + ", recommendReason=" + this.LIZJ + ", isRelatedVideo=" + this.LIZLLL + ", activityCard=" + this.LJ + ", cardType=" + this.LJFF + ", isUserInterestedTag=" + this.LJI + ", sortInfo=" + this.LJII + ", chosenCoverUrl=" + this.LJIIIIZZ + ", recommendDesc=" + this.LJIIIZ + ", position=" + this.LJIIJ + ", isSkeleton=" + this.LJIIJJI + ", isShow=" + this.LJIIL + ", type=" + this.LJIILIIL + ", commentList=" + this.LJIILJJIL + ", lynxCommonCard=" + this.LJIILL + ')';
    }

    public final C414010G5c LIZ() {
        return this.LJ;
    }

    public final Aweme LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final LearnFeedCommonCardStruct LIZLLL() {
        return this.LJIILL;
    }

    public final C0G5Z LJ() {
        return this.LJII;
    }

    public final int LJFF() {
        return this.LJIILIIL;
    }

    public final boolean LJI() {
        return this.LIZLLL;
    }

    public final boolean LJII() {
        return this.LJI;
    }

    public final void LJIIIIZZ(Aweme aweme) {
        this.LIZ = aweme;
    }

    public C414000G5b(Aweme aweme, String str, C414020G5d c414020G5d, boolean z, C414010G5c c414010G5c, int i, boolean z2, C0G5Z c0g5z, String str2, String str3, int i2, boolean z3, boolean z4, int i3, List<CommentStruct> list, LearnFeedCommonCardStruct learnFeedCommonCardStruct) {
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = c414020G5d;
        this.LIZLLL = z;
        this.LJ = c414010G5c;
        this.LJFF = i;
        this.LJI = z2;
        this.LJII = c0g5z;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = str3;
        this.LJIIJ = i2;
        this.LJIIJJI = z3;
        this.LJIIL = z4;
        this.LJIILIIL = i3;
        this.LJIILJJIL = list;
        this.LJIILL = learnFeedCommonCardStruct;
    }

    public C414000G5b(Aweme aweme, String str, C414020G5d c414020G5d, boolean z, C414010G5c c414010G5c, int i, boolean z2, C0G5Z c0g5z, String str2, String str3, int i2, boolean z3, boolean z4, int i3, List list, LearnFeedCommonCardStruct learnFeedCommonCardStruct, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : aweme, (i4 & 2) != 0 ? null : str, (i4 & 4) != 0 ? null : c414020G5d, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? null : c414010G5c, (i4 & 32) != 0 ? CardType.NORMAL.getType() : i, (i4 & 64) != 0 ? false : z2, (i4 & 128) != 0 ? null : c0g5z, (i4 & 256) != 0 ? null : str2, (i4 & 512) != 0 ? null : str3, (i4 & 1024) != 0 ? 0 : i2, (i4 & 2048) != 0 ? false : z3, (i4 & 4096) != 0 ? false : z4, (i4 & 8192) == 0 ? i3 : 0, (i4 & 16384) != 0 ? null : list, (i4 & 32768) != 0 ? null : learnFeedCommonCardStruct);
    }
}
