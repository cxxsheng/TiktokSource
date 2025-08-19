package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.125q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197415125q {

    @SerializedName("audioBitrate")
    public final Integer LIZ;

    @SerializedName("audioLostRate")
    public final Double LIZIZ;

    @SerializedName("audioRtt")
    public final Integer LIZJ;

    @SerializedName("videoBitrate")
    public final Integer LIZLLL;

    @SerializedName("videoLostRate")
    public final Double LJ;

    @SerializedName("videoRtt")
    public final Integer LJFF;

    @SerializedName("blockCount")
    public final Integer LJI;

    @SerializedName("blockDuration")
    public final Integer LJII;

    @SerializedName("blockStatisticDuration")
    public final Integer LJIIIIZZ;

    @SerializedName("videoDecodeFrameRate")
    public final Integer LJIIIZ;

    @SerializedName("videoRenderFrameRate")
    public final Integer LJIIJ;

    @SerializedName("netQuality")
    public final Integer LJIIJJI;

    @SerializedName("codecType")
    public final Integer LJIIL;

    @SerializedName("videoJitter")
    public final Integer LJIILIIL;

    @SerializedName("audioJitter")
    public final Integer LJIILJJIL;

    @SerializedName("videoWidth")
    public final Integer LJIILL;

    @SerializedName("videoHeight")
    public final Integer LJIILLIIL;

    @SerializedName("receivedVideoBitrate")
    public final Float LJIIZILJ;

    @SerializedName("receivedAudioBitrate")
    public final Float LJIJ;

    @SerializedName("rxCellularKBitrate")
    public final Integer LJIJI;

    @SerializedName("txCellularKBitrate")
    public final Integer LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C197415125q)) {
            return false;
        }
        C197415125q c197415125q = (C197415125q) obj;
        return Intrinsics.areEqual(this.LIZ, c197415125q.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c197415125q.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c197415125q.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c197415125q.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c197415125q.LJ) && Intrinsics.areEqual(this.LJFF, c197415125q.LJFF) && Intrinsics.areEqual(this.LJI, c197415125q.LJI) && Intrinsics.areEqual(this.LJII, c197415125q.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c197415125q.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c197415125q.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c197415125q.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c197415125q.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c197415125q.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c197415125q.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c197415125q.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c197415125q.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c197415125q.LJIILLIIL) && Intrinsics.areEqual((Object) this.LJIIZILJ, (Object) c197415125q.LJIIZILJ) && Intrinsics.areEqual((Object) this.LJIJ, (Object) c197415125q.LJIJ) && Intrinsics.areEqual(this.LJIJI, c197415125q.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c197415125q.LJIJJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Double d = this.LIZIZ;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Double d2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Integer num4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Integer num11 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (num11 == null ? 0 : num11.hashCode())) * 31;
        Integer num12 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (num12 == null ? 0 : num12.hashCode())) * 31;
        Integer num13 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (num13 == null ? 0 : num13.hashCode())) * 31;
        Integer num14 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (num14 == null ? 0 : num14.hashCode())) * 31;
        Integer num15 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (num15 == null ? 0 : num15.hashCode())) * 31;
        Float f = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LJIJ;
        int iHashCode19 = (iHashCode18 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num16 = this.LJIJI;
        int iHashCode20 = (iHashCode19 + (num16 == null ? 0 : num16.hashCode())) * 31;
        Integer num17 = this.LJIJJ;
        return iHashCode20 + (num17 != null ? num17.hashCode() : 0);
    }

    public final String toString() {
        return "PerformanceEvent(audioBitrate=" + this.LIZ + ", audioLostRate=" + this.LIZIZ + ", audioRtt=" + this.LIZJ + ", videoBitrate=" + this.LIZLLL + ", videoLostRate=" + this.LJ + ", videoRtt=" + this.LJFF + ", blockCount=" + this.LJI + ", blockDuration=" + this.LJII + ", blockStatisticDuration=" + this.LJIIIIZZ + ", videoDecodeFrameRate=" + this.LJIIIZ + ", videoRenderFrameRate=" + this.LJIIJ + ", netQuality=" + this.LJIIJJI + ", codecType=" + this.LJIIL + ", videoJitter=" + this.LJIILIIL + ", audioJitter=" + this.LJIILJJIL + ", videoWidth=" + this.LJIILL + ", videoHeight=" + this.LJIILLIIL + ", receivedVideoBitrate=" + this.LJIIZILJ + ", receivedAudioBitrate=" + this.LJIJ + ", rxCellularKBitrate=" + this.LJIJI + ", txCellularKBitrate=" + this.LJIJJ + ')';
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LJIILJJIL;
    }

    public final Double LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final Integer LJ() {
        return this.LJI;
    }

    public final Integer LJFF() {
        return this.LJII;
    }

    public final Integer LJI() {
        return this.LJIIIIZZ;
    }

    public final Integer LJII() {
        return this.LJIIL;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final Float LJIIIZ() {
        return this.LJIJ;
    }

    public final Float LJIIJ() {
        return this.LJIIZILJ;
    }

    public final Integer LJIIJJI() {
        return this.LJIJI;
    }

    public final Integer LJIIL() {
        return this.LJIJJ;
    }

    public final Integer LJIILIIL() {
        return this.LIZLLL;
    }

    public final Integer LJIILJJIL() {
        return this.LJIIIZ;
    }

    public final Integer LJIILL() {
        return this.LJIILLIIL;
    }

    public final Integer LJIILLIIL() {
        return this.LJIILIIL;
    }

    public final Double LJIIZILJ() {
        return this.LJ;
    }

    public final Integer LJIJ() {
        return this.LJIIJ;
    }

    public final Integer LJIJI() {
        return this.LJFF;
    }

    public final Integer LJIJJ() {
        return this.LJIILL;
    }

    public C197415125q() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C197415125q(Integer num, Double d, Integer num2, Integer num3, Double d2, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, Integer num13, Integer num14, Integer num15, Float f, Float f2, Integer num16, Integer num17) {
        this.LIZ = num;
        this.LIZIZ = d;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = d2;
        this.LJFF = num4;
        this.LJI = num5;
        this.LJII = num6;
        this.LJIIIIZZ = num7;
        this.LJIIIZ = num8;
        this.LJIIJ = num9;
        this.LJIIJJI = num10;
        this.LJIIL = num11;
        this.LJIILIIL = num12;
        this.LJIILJJIL = num13;
        this.LJIILL = num14;
        this.LJIILLIIL = num15;
        this.LJIIZILJ = f;
        this.LJIJ = f2;
        this.LJIJI = num16;
        this.LJIJJ = num17;
    }
}
