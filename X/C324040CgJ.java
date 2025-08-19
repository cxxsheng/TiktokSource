package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CgJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324040CgJ {

    @SerializedName("comment_count")
    public final long LIZ;

    @SerializedName("comment_id")
    public final long LIZIZ;

    @SerializedName("store_comment_count")
    public final long LIZJ;

    @SerializedName("buyer_show_count")
    public final long LIZLLL;

    @SerializedName("buyer_show_id_list")
    public final List<String> LJ;

    @SerializedName("comment_tag_sentiments")
    public final List<String> LJFF;

    @SerializedName("comment_tag_num")
    public final List<String> LJI;

    @SerializedName("comment_tag_real_num")
    public final List<String> LJII;

    @SerializedName("comment_tag_name")
    public final List<String> LJIIIIZZ;

    @SerializedName("comment_tags_count")
    public final long LJIIIZ;

    @SerializedName("store_comment_tag_sentiments")
    public final List<String> LJIIJ;

    @SerializedName("store_comment_tag_num")
    public final List<String> LJIIJJI;

    @SerializedName("store_comment_tag_real_num")
    public final List<String> LJIIL;

    @SerializedName("store_comment_tag_name")
    public final List<String> LJIILIIL;

    @SerializedName("store_comment_tags_count")
    public final long LJIILJJIL;

    @SerializedName("question_num")
    public final int LJIILL;

    @SerializedName("question_id_list")
    public final List<Long> LJIILLIIL;

    @SerializedName("comment_rank")
    public final Long LJIIZILJ;

    @SerializedName("kol_all_video_cnt")
    public final int LJIJ;

    @SerializedName("video_group_type")
    public final String LJIJI;

    @SerializedName("product_comment_module")
    public final String LJIJJ;

    @SerializedName("with_same_comment")
    public final Integer LJIJJLI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C324040CgJ)) {
            return false;
        }
        C324040CgJ c324040CgJ = (C324040CgJ) obj;
        return this.LIZ == c324040CgJ.LIZ && this.LIZIZ == c324040CgJ.LIZIZ && this.LIZJ == c324040CgJ.LIZJ && this.LIZLLL == c324040CgJ.LIZLLL && Intrinsics.areEqual(this.LJ, c324040CgJ.LJ) && Intrinsics.areEqual(this.LJFF, c324040CgJ.LJFF) && Intrinsics.areEqual(this.LJI, c324040CgJ.LJI) && Intrinsics.areEqual(this.LJII, c324040CgJ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c324040CgJ.LJIIIIZZ) && this.LJIIIZ == c324040CgJ.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c324040CgJ.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c324040CgJ.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c324040CgJ.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c324040CgJ.LJIILIIL) && this.LJIILJJIL == c324040CgJ.LJIILJJIL && this.LJIILL == c324040CgJ.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c324040CgJ.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c324040CgJ.LJIIZILJ) && this.LJIJ == c324040CgJ.LJIJ && Intrinsics.areEqual(this.LJIJI, c324040CgJ.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c324040CgJ.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c324040CgJ.LJIJJLI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZJ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LIZLLL;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        List<String> list = this.LJ;
        int iHashCode = (i4 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJFF;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJI;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJII;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.LJIIIIZZ;
        int iHashCode5 = list5 == null ? 0 : list5.hashCode();
        long j5 = this.LJIIIZ;
        int i5 = (((iHashCode4 + iHashCode5) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        List<String> list6 = this.LJIIJ;
        int iHashCode6 = (i5 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<String> list7 = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (list7 == null ? 0 : list7.hashCode())) * 31;
        List<String> list8 = this.LJIIL;
        int iHashCode8 = (iHashCode7 + (list8 == null ? 0 : list8.hashCode())) * 31;
        List<String> list9 = this.LJIILIIL;
        int iHashCode9 = list9 == null ? 0 : list9.hashCode();
        long j6 = this.LJIILJJIL;
        int i6 = (((((iHashCode8 + iHashCode9) * 31) + ((int) ((j6 >>> 32) ^ j6))) * 31) + this.LJIILL) * 31;
        List<Long> list10 = this.LJIILLIIL;
        int iHashCode10 = (i6 + (list10 == null ? 0 : list10.hashCode())) * 31;
        Long l = this.LJIIZILJ;
        int iHashCode11 = (((iHashCode10 + (l == null ? 0 : l.hashCode())) * 31) + this.LJIJ) * 31;
        String str = this.LJIJI;
        int iHashCode12 = (iHashCode11 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIJJ;
        int iHashCode13 = (iHashCode12 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJIJJLI;
        return iHashCode13 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "AnchorV4CommentTrackMeta(commentCount=" + this.LIZ + ", commentId=" + this.LIZIZ + ", storeCommentCount=" + this.LIZJ + ", buyerShowCount=" + this.LIZLLL + ", buyerShowIdList=" + this.LJ + ", commentTagSentiments=" + this.LJFF + ", commentTagNum=" + this.LJI + ", commentTagRealNum=" + this.LJII + ", commentTagName=" + this.LJIIIIZZ + ", commentTagsCount=" + this.LJIIIZ + ", storeCommentTagSentiments=" + this.LJIIJ + ", storeCommentTagNum=" + this.LJIIJJI + ", storeCommentTagRealNum=" + this.LJIIL + ", storeCommentTagName=" + this.LJIILIIL + ", storeCommentTagsCount=" + this.LJIILJJIL + ", questionNum=" + this.LJIILL + ", questionIdList=" + this.LJIILLIIL + ", userCommentLevel=" + this.LJIIZILJ + ", kolAllVideoCnt=" + this.LJIJ + ", videoGroupType=" + this.LJIJI + ", productCommentModule=" + this.LJIJJ + ", withSameComment=" + this.LJIJJLI + ')';
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final List<String> LJ() {
        return this.LJIIIIZZ;
    }

    public final List<String> LJFF() {
        return this.LJI;
    }

    public final List<String> LJI() {
        return this.LJII;
    }

    public final List<String> LJII() {
        return this.LJFF;
    }

    public final long LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final int LJIIIZ() {
        return this.LJIJ;
    }

    public final String LJIIJ() {
        return this.LJIJJ;
    }

    public final List<Long> LJIIJJI() {
        return this.LJIILLIIL;
    }

    public final int LJIIL() {
        return this.LJIILL;
    }

    public final long LJIILIIL() {
        return this.LIZJ;
    }

    public final List<String> LJIILJJIL() {
        return this.LJIILIIL;
    }

    public final List<String> LJIILL() {
        return this.LJIIJJI;
    }

    public final List<String> LJIILLIIL() {
        return this.LJIIL;
    }

    public final List<String> LJIIZILJ() {
        return this.LJIIJ;
    }

    public final long LJIJ() {
        return this.LJIILJJIL;
    }

    public final Long LJIJI() {
        return this.LJIIZILJ;
    }

    public final String LJIJJ() {
        return this.LJIJI;
    }

    public final Integer LJIJJLI() {
        return this.LJIJJLI;
    }

    public C324040CgJ() {
        this(0L, 0L, 0L, 0L, null, null, null, null, null, 0L, null, null, null, null, 0L, 0, null, null, 0, null, null, null);
    }

    public C324040CgJ(long j, long j2, long j3, long j4, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, long j5, List<String> list6, List<String> list7, List<String> list8, List<String> list9, long j6, int i, List<Long> list10, Long l, int i2, String str, String str2, Integer num) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = list;
        this.LJFF = list2;
        this.LJI = list3;
        this.LJII = list4;
        this.LJIIIIZZ = list5;
        this.LJIIIZ = j5;
        this.LJIIJ = list6;
        this.LJIIJJI = list7;
        this.LJIIL = list8;
        this.LJIILIIL = list9;
        this.LJIILJJIL = j6;
        this.LJIILL = i;
        this.LJIILLIIL = list10;
        this.LJIIZILJ = l;
        this.LJIJ = i2;
        this.LJIJI = str;
        this.LJIJJ = str2;
        this.LJIJJLI = num;
    }
}
