package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695410u6y {

    @SerializedName("send_uniq_id")
    public String LIZ;

    @SerializedName("spu_id")
    public String LIZIZ;

    @SerializedName("sku_id")
    public String LIZJ;

    @SerializedName("content_id")
    public String LIZLLL;

    @SerializedName("timestamp")
    public Long LJ;

    @SerializedName("sign")
    public String LJFF;

    @SerializedName("episode_rank")
    public Long LJI;

    @SerializedName("biz_type")
    public Integer LJII;

    @SerializedName("unlock_episode")
    public Integer LJIIIIZZ;

    @SerializedName("watch_duration")
    public Long LJIIIZ;

    @SerializedName("ad_rank")
    public Integer LJIIJ;

    @SerializedName("total_ad_count")
    public Integer LJIIJJI;

    @SerializedName("start_time")
    public Long LJIIL;

    @SerializedName("end_time")
    public Long LJIILIIL;

    @SerializedName("required_count")
    public Integer LJIILJJIL;

    @SerializedName("finished_count")
    public Integer LJIILL;

    @SerializedName("finished_progress")
    public Integer LJIILLIIL;

    @SerializedName("after_finished_count")
    public Integer LJIIZILJ;

    @SerializedName("after_finished_progress")
    public Integer LJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1695410u6y)) {
            return false;
        }
        C1695410u6y c1695410u6y = (C1695410u6y) obj;
        return Intrinsics.areEqual(this.LIZ, c1695410u6y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1695410u6y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1695410u6y.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1695410u6y.LIZLLL) && Intrinsics.areEqual(this.LJ, c1695410u6y.LJ) && Intrinsics.areEqual(this.LJFF, c1695410u6y.LJFF) && Intrinsics.areEqual(this.LJI, c1695410u6y.LJI) && Intrinsics.areEqual(this.LJII, c1695410u6y.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1695410u6y.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1695410u6y.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1695410u6y.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1695410u6y.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1695410u6y.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1695410u6y.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1695410u6y.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1695410u6y.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1695410u6y.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1695410u6y.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1695410u6y.LJIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num3 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l4 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Integer num5 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.LJIJ;
        return iHashCode18 + (num9 != null ? num9.hashCode() : 0);
    }

    public final String toString() {
        return "SendAwardBaseConfig(uniqId=" + this.LIZ + ", spuID=" + this.LIZIZ + ", skuID=" + this.LIZJ + ", contentID=" + this.LIZLLL + ", timestamp=" + this.LJ + ", sign=" + this.LJFF + ", episode=" + this.LJI + ", biz=" + this.LJII + ", unlockContent=" + this.LJIIIIZZ + ", watchDuration=" + this.LJIIIZ + ", adRank=" + this.LJIIJ + ", totalAdCount=" + this.LJIIJJI + ", startTime=" + this.LJIIL + ", endTime=" + this.LJIILIIL + ", requiredCount=" + this.LJIILJJIL + ", finishedCount=" + this.LJIILL + ", finishedProgress=" + this.LJIILLIIL + ", afterFinishedCount=" + this.LJIIZILJ + ", afterFinishedProgress=" + this.LJIJ + ')';
    }

    public final Integer LIZ() {
        return this.LJIIZILJ;
    }

    public final Integer LIZIZ() {
        return this.LJIJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Long LIZLLL() {
        return this.LJI;
    }

    public final Integer LJ() {
        return this.LJIILL;
    }

    public final Integer LJFF() {
        return this.LJIILJJIL;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final Long LJIIIZ() {
        return this.LJIIIZ;
    }

    public C1695410u6y() {
        this("", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void LJIIJ(Integer num) {
        this.LJIIZILJ = num;
    }

    public final void LJIIJJI(Integer num) {
        this.LJIJ = num;
    }

    public final void LJIIL(Integer num) {
        this.LJII = num;
    }

    public final void LJIILIIL(String str) {
        this.LIZLLL = str;
    }

    public final void LJIILJJIL(Long l) {
        this.LJI = l;
    }

    public final void LJIILL(Integer num) {
        this.LJIILL = num;
    }

    public final void LJIILLIIL(Integer num) {
        this.LJIILLIIL = num;
    }

    public final void LJIIZILJ(Integer num) {
        this.LJIILJJIL = num;
    }

    public final void LJIJ(String str) {
        this.LJFF = str;
    }

    public final void LJIJI(String str) {
        this.LIZJ = str;
    }

    public final void LJIJJ(String str) {
        this.LIZIZ = str;
    }

    public final void LJIJJLI(Long l) {
        this.LJ = l;
    }

    public final void LJIL(String str) {
        this.LIZ = str;
    }

    public C1695410u6y(String str, String str2, String str3, String str4, Long l, String str5, Long l2, Integer num, Integer num2, Long l3, Integer num3, Integer num4, Long l4, Long l5, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = l;
        this.LJFF = str5;
        this.LJI = l2;
        this.LJII = num;
        this.LJIIIIZZ = num2;
        this.LJIIIZ = l3;
        this.LJIIJ = num3;
        this.LJIIJJI = num4;
        this.LJIIL = l4;
        this.LJIILIIL = l5;
        this.LJIILJJIL = num5;
        this.LJIILL = num6;
        this.LJIILLIIL = num7;
        this.LJIIZILJ = num8;
        this.LJIJ = num9;
    }
}
