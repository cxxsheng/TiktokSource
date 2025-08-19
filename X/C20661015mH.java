package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.api.BenefitInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15mH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20661015mH {

    @SerializedName("return_page")
    public final Integer LIZ;

    @SerializedName("product")
    public final C20660615mD LIZIZ;

    @SerializedName("ecom_video")
    public final C20661915mQ LIZJ;

    @SerializedName("ecom_live")
    public final C20661715mO LIZLLL;

    @SerializedName("ecom_activity")
    public final C20661115mI LJ;

    @SerializedName("shop_guide_info")
    public final C337750D5u LJFF;

    @SerializedName("poster_info")
    public final C1919770zwq LJI;

    @SerializedName("qr_lynx_info")
    public final C1919770zwq LJII;

    @SerializedName("bcm_share_id")
    public final String LJIIIIZZ;

    @SerializedName("share_id")
    public final String LJIIIZ;

    @SerializedName("share_extra_info")
    public final String LJIIJ;

    @SerializedName("panel_info")
    public final C20659815m5 LJIIJJI;

    @SerializedName("benefit_info")
    public final BenefitInfo LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20661015mH)) {
            return false;
        }
        C20661015mH c20661015mH = (C20661015mH) obj;
        return Intrinsics.areEqual(this.LIZ, c20661015mH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20661015mH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20661015mH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20661015mH.LIZLLL) && Intrinsics.areEqual(this.LJ, c20661015mH.LJ) && Intrinsics.areEqual(this.LJFF, c20661015mH.LJFF) && Intrinsics.areEqual(this.LJI, c20661015mH.LJI) && Intrinsics.areEqual(this.LJII, c20661015mH.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20661015mH.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20661015mH.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20661015mH.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20661015mH.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c20661015mH.LJIIL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C20660615mD c20660615mD = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c20660615mD == null ? 0 : c20660615mD.hashCode())) * 31;
        C20661915mQ c20661915mQ = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c20661915mQ == null ? 0 : c20661915mQ.hashCode())) * 31;
        C20661715mO c20661715mO = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c20661715mO == null ? 0 : c20661715mO.hashCode())) * 31;
        C20661115mI c20661115mI = this.LJ;
        int iHashCode5 = (iHashCode4 + (c20661115mI == null ? 0 : c20661115mI.hashCode())) * 31;
        C337750D5u c337750D5u = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c337750D5u == null ? 0 : c337750D5u.hashCode())) * 31;
        C1919770zwq c1919770zwq = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1919770zwq == null ? 0 : c1919770zwq.hashCode())) * 31;
        C1919770zwq c1919770zwq2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (c1919770zwq2 == null ? 0 : c1919770zwq2.hashCode())) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C20659815m5 c20659815m5 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (c20659815m5 == null ? 0 : c20659815m5.hashCode())) * 31;
        BenefitInfo benefitInfo = this.LJIIL;
        return iHashCode12 + (benefitInfo != null ? benefitInfo.hashCode() : 0);
    }

    public final String toString() {
        return "ShareProductData(returnPage=" + this.LIZ + ", product=" + this.LIZIZ + ", ecomVideo=" + this.LIZJ + ", ecomLive=" + this.LIZLLL + ", ecomActivity=" + this.LJ + ", shopGuideInfo=" + this.LJFF + ", posterInfo=" + this.LJI + ", qrLynxInfo=" + this.LJII + ", bcmShareId=" + this.LJIIIIZZ + ", shareId=" + this.LJIIIZ + ", shareExtraInfo=" + this.LJIIJ + ", panelInfo=" + this.LJIIJJI + ", benefitInfo=" + this.LJIIL + ')';
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final BenefitInfo LIZIZ() {
        return this.LJIIL;
    }

    public final C20661115mI LIZJ() {
        return this.LJ;
    }

    public final C20661715mO LIZLLL() {
        return this.LIZLLL;
    }

    public final C20661915mQ LJ() {
        return this.LIZJ;
    }

    public final C20659815m5 LJFF() {
        return this.LJIIJJI;
    }

    public final C1919770zwq LJI() {
        return this.LJI;
    }

    public final C20660615mD LJII() {
        return this.LIZIZ;
    }

    public final C1919770zwq LJIIIIZZ() {
        return this.LJII;
    }

    public final Integer LJIIIZ() {
        return this.LIZ;
    }

    public final String LJIIJ() {
        return this.LJIIJ;
    }

    public final String LJIIJJI() {
        return this.LJIIIZ;
    }

    public final C337750D5u LJIIL() {
        return this.LJFF;
    }

    public C20661015mH() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C20661015mH(Integer num, C20660615mD c20660615mD, C20661915mQ c20661915mQ, C20661715mO c20661715mO, C20661115mI c20661115mI, C337750D5u c337750D5u, C1919770zwq c1919770zwq, C1919770zwq c1919770zwq2, String str, String str2, String str3, C20659815m5 c20659815m5, BenefitInfo benefitInfo) {
        this.LIZ = num;
        this.LIZIZ = c20660615mD;
        this.LIZJ = c20661915mQ;
        this.LIZLLL = c20661715mO;
        this.LJ = c20661115mI;
        this.LJFF = c337750D5u;
        this.LJI = c1919770zwq;
        this.LJII = c1919770zwq2;
        this.LJIIIIZZ = str;
        this.LJIIIZ = str2;
        this.LJIIJ = str3;
        this.LJIIJJI = c20659815m5;
        this.LJIIL = benefitInfo;
    }
}
