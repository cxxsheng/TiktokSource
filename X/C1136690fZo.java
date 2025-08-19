package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136690fZo {

    @SerializedName("back_ground")
    public final C1140760fgN LIZ;

    @SerializedName("guide_info")
    public final C1137920fbn LIZIZ;

    @SerializedName("commend_info")
    public final C1137050faO LIZJ;

    @SerializedName("show_time_config")
    public final C405030Fne LIZLLL;

    @SerializedName("jump")
    public final C1137940fbp LJ;

    @SerializedName("lucky_bag_guide_time")
    public final C964640b6J LJFF;

    @SerializedName("pendant")
    public final C1132990fTq LJI;

    @SerializedName("pendant_extended_info")
    public final C1130260fPR LJII;

    @SerializedName("guide_style")
    public final Integer LJIIIIZZ;

    @SerializedName("is_from_low_retain")
    public final Boolean LJIIIZ;

    @SerializedName("assistant_style")
    public final Integer LJIIJ;

    @SerializedName("assistant_resource")
    public final C1133190fUA LJIIJJI;

    @SerializedName("assistant_btn_text")
    public final String LJIIL;

    @SerializedName("log_extra")
    public final Map<String, String> LJIILIIL;

    @SerializedName("android_dy_pendant_info")
    public final CoinPendantConf LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1136690fZo)) {
            return false;
        }
        C1136690fZo c1136690fZo = (C1136690fZo) obj;
        return Intrinsics.areEqual(this.LIZ, c1136690fZo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1136690fZo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1136690fZo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1136690fZo.LIZLLL) && Intrinsics.areEqual(this.LJ, c1136690fZo.LJ) && Intrinsics.areEqual(this.LJFF, c1136690fZo.LJFF) && Intrinsics.areEqual(this.LJI, c1136690fZo.LJI) && Intrinsics.areEqual(this.LJII, c1136690fZo.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1136690fZo.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1136690fZo.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1136690fZo.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1136690fZo.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1136690fZo.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1136690fZo.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1136690fZo.LJIILJJIL);
    }

    public final int hashCode() {
        C1140760fgN c1140760fgN = this.LIZ;
        int iHashCode = (c1140760fgN == null ? 0 : c1140760fgN.hashCode()) * 31;
        C1137920fbn c1137920fbn = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1137920fbn == null ? 0 : c1137920fbn.hashCode())) * 31;
        C1137050faO c1137050faO = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1137050faO == null ? 0 : c1137050faO.hashCode())) * 31;
        C405030Fne c405030Fne = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c405030Fne == null ? 0 : c405030Fne.hashCode())) * 31;
        C1137940fbp c1137940fbp = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1137940fbp == null ? 0 : c1137940fbp.hashCode())) * 31;
        C964640b6J c964640b6J = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c964640b6J == null ? 0 : c964640b6J.hashCode())) * 31;
        C1132990fTq c1132990fTq = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1132990fTq == null ? 0 : c1132990fTq.hashCode())) * 31;
        C1130260fPR c1130260fPR = this.LJII;
        int iHashCode8 = (iHashCode7 + (c1130260fPR == null ? 0 : c1130260fPR.hashCode())) * 31;
        Integer num = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
        C1133190fUA c1133190fUA = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (c1133190fUA == null ? 0 : c1133190fUA.hashCode())) * 31;
        String str = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (map == null ? 0 : map.hashCode())) * 31;
        CoinPendantConf coinPendantConf = this.LJIILJJIL;
        return iHashCode14 + (coinPendantConf != null ? coinPendantConf.hashCode() : 0);
    }

    public final String toString() {
        return "DyliteAssistantModel(backGround=" + this.LIZ + ", guideInfo=" + this.LIZIZ + ", commendInfo=" + this.LIZJ + ", showTimeConfig=" + this.LIZLLL + ", jump=" + this.LJ + ", luckyBagGuideTime=" + this.LJFF + ", pendant=" + this.LJI + ", taskExtendAreaInfo=" + this.LJII + ", guideStyle=" + this.LJIIIIZZ + ", isFromLowRetain=" + this.LJIIIZ + ", assistantStyle=" + this.LJIIJ + ", assistantResource=" + this.LJIIJJI + ", assistantBtnText=" + this.LJIIL + ", logExtra=" + this.LJIILIIL + ", dyPendantInfo=" + this.LJIILJJIL + ')';
    }

    public final String LIZ() {
        return this.LJIIL;
    }

    public final C1133190fUA LIZIZ() {
        return this.LJIIJJI;
    }

    public final Integer LIZJ() {
        return this.LJIIJ;
    }

    public final C1140760fgN LIZLLL() {
        return this.LIZ;
    }

    public final C1137050faO LJ() {
        return this.LIZJ;
    }

    public final CoinPendantConf LJFF() {
        return this.LJIILJJIL;
    }

    public final C1137920fbn LJI() {
        return this.LIZIZ;
    }

    public final Integer LJII() {
        return this.LJIIIIZZ;
    }

    public final C1137940fbp LJIIIIZZ() {
        return this.LJ;
    }

    public final Map<String, String> LJIIIZ() {
        return this.LJIILIIL;
    }

    public final C964640b6J LJIIJ() {
        return this.LJFF;
    }

    public final C1132990fTq LJIIJJI() {
        return this.LJI;
    }

    public final C405030Fne LJIIL() {
        return this.LIZLLL;
    }

    public final C1130260fPR LJIILIIL() {
        return this.LJII;
    }

    public final Boolean LJIILJJIL() {
        return this.LJIIIZ;
    }

    public C1136690fZo() {
        this(null, null, null, null, null, null, null, null, null, Boolean.FALSE, 0, null, null, null, null);
    }

    public C1136690fZo(C1140760fgN c1140760fgN, C1137920fbn c1137920fbn, C1137050faO c1137050faO, C405030Fne c405030Fne, C1137940fbp c1137940fbp, C964640b6J c964640b6J, C1132990fTq c1132990fTq, C1130260fPR c1130260fPR, Integer num, Boolean bool, Integer num2, C1133190fUA c1133190fUA, String str, Map<String, String> map, CoinPendantConf coinPendantConf) {
        this.LIZ = c1140760fgN;
        this.LIZIZ = c1137920fbn;
        this.LIZJ = c1137050faO;
        this.LIZLLL = c405030Fne;
        this.LJ = c1137940fbp;
        this.LJFF = c964640b6J;
        this.LJI = c1132990fTq;
        this.LJII = c1130260fPR;
        this.LJIIIIZZ = num;
        this.LJIIIZ = bool;
        this.LJIIJ = num2;
        this.LJIIJJI = c1133190fUA;
        this.LJIIL = str;
        this.LJIILIIL = map;
        this.LJIILJJIL = coinPendantConf;
    }
}
