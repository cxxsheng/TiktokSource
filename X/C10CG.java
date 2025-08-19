package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10CG, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CG {

    @SerializedName("aweme_id")
    public final String LIZ;

    @SerializedName("album_id")
    public final String LIZIZ;

    @SerializedName("group_source")
    public final int LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    @SerializedName("sub_title")
    public final String LJ;

    @SerializedName("label")
    public final int LJFF;

    @SerializedName("label_text")
    public final String LJI;

    @SerializedName("cover")
    public final UrlModel LJII;

    @SerializedName("cover_list")
    public final ArrayList<C300710Bjm> LJIIIIZZ;

    @SerializedName("type_list")
    public final List<Integer> LJIIIZ;

    @SerializedName("score")
    public final String LJIIJ;

    @SerializedName("status")
    public final int LJIIJJI;

    @SerializedName("is_collect")
    public int LJIIL;

    @SerializedName("episode_update_at")
    public int LJIILIIL;

    @SerializedName("seqs_count")
    public int LJIILJJIL;

    @SerializedName("free_start_time")
    public Long LJIILL;

    @SerializedName("free_end_time")
    public Long LJIILLIIL;

    @SerializedName("has_subscribe")
    public Integer LJIIZILJ;

    @SerializedName("appointment_id")
    public final String LJIJ;

    @SerializedName("schema")
    public String LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10CG)) {
            return false;
        }
        C10CG c10cg = (C10CG) obj;
        return Intrinsics.areEqual(this.LIZ, c10cg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10cg.LIZIZ) && this.LIZJ == c10cg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c10cg.LIZLLL) && Intrinsics.areEqual(this.LJ, c10cg.LJ) && this.LJFF == c10cg.LJFF && Intrinsics.areEqual(this.LJI, c10cg.LJI) && Intrinsics.areEqual(this.LJII, c10cg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c10cg.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c10cg.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c10cg.LJIIJ) && this.LJIIJJI == c10cg.LJIIJJI && this.LJIIL == c10cg.LJIIL && this.LJIILIIL == c10cg.LJIILIIL && this.LJIILJJIL == c10cg.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c10cg.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c10cg.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c10cg.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c10cg.LJIJ) && Intrinsics.areEqual(this.LJIJI, c10cg.LJIJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJFF) * 31;
        String str5 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        UrlModel urlModel = this.LJII;
        int iHashCode6 = (iHashCode5 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        ArrayList<C300710Bjm> arrayList = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        List<Integer> list = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.LJIIJ;
        int iHashCode9 = (((((((((iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31) + this.LJIILIIL) * 31) + this.LJIILJJIL) * 31;
        Long l = this.LJIILL;
        int iHashCode10 = (iHashCode9 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJIILLIIL;
        int iHashCode11 = (iHashCode10 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LJIIZILJ;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.LJIJ;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIJI;
        return iHashCode13 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "LongAlbumInfo(awemeId=" + this.LIZ + ", albumId=" + this.LIZIZ + ", groupSource=" + this.LIZJ + ", title=" + this.LIZLLL + ", subTitle=" + this.LJ + ", label=" + this.LJFF + ", labelText=" + this.LJI + ", cover=" + this.LJII + ", coverList=" + this.LJIIIIZZ + ", typeList=" + this.LJIIIZ + ", score=" + this.LJIIJ + ", status=" + this.LJIIJJI + ", isCollect=" + this.LJIIL + ", episodeUpdateAt=" + this.LJIILIIL + ", seqsCount=" + this.LJIILJJIL + ", startTime=" + this.LJIILL + ", endTime=" + this.LJIILLIIL + ", hasSubscribe=" + this.LJIIZILJ + ", appointmentId=" + this.LJIJ + ", schema=" + this.LJIJI + ')';
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJIJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final UrlModel LIZLLL() {
        return this.LJII;
    }

    public final ArrayList<C300710Bjm> LJ() {
        return this.LJIIIIZZ;
    }

    public final Long LJFF() {
        return this.LJIILLIIL;
    }

    public final int LJI() {
        return this.LIZJ;
    }

    public final Integer LJII() {
        return this.LJIIZILJ;
    }

    public final int LJIIIIZZ() {
        return this.LJFF;
    }

    public final String LJIIIZ() {
        return this.LJIJI;
    }

    public final String LJIIJ() {
        return this.LJIIJ;
    }

    public final int LJIIJJI() {
        return this.LJIILJJIL;
    }

    public final Long LJIIL() {
        return this.LJIILL;
    }

    public final int LJIILIIL() {
        return this.LJIIJJI;
    }

    public final String LJIILJJIL() {
        return this.LJ;
    }

    public final String LJIILL() {
        return this.LIZLLL;
    }

    public final List<Integer> LJIILLIIL() {
        return this.LJIIIZ;
    }

    public final int LJIIZILJ() {
        return this.LJIIL;
    }

    public C10CG() {
        this(null, null, 0, null, null, 0, null, null, null, null, null, 0, 0, 0, 0, 0L, 0L, 0, null, null);
    }

    public final void LJIJ(int i) {
        this.LJIIL = i;
    }

    public final void LJIJI(Integer num) {
        this.LJIIZILJ = num;
    }

    public C10CG(String str, String str2, int i, String str3, String str4, int i2, String str5, UrlModel urlModel, ArrayList<C300710Bjm> arrayList, List<Integer> list, String str6, int i3, int i4, int i5, int i6, Long l, Long l2, Integer num, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = i2;
        this.LJI = str5;
        this.LJII = urlModel;
        this.LJIIIIZZ = arrayList;
        this.LJIIIZ = list;
        this.LJIIJ = str6;
        this.LJIIJJI = i3;
        this.LJIIL = i4;
        this.LJIILIIL = i5;
        this.LJIILJJIL = i6;
        this.LJIILL = l;
        this.LJIILLIIL = l2;
        this.LJIIZILJ = num;
        this.LJIJ = str7;
        this.LJIJI = str8;
    }
}
