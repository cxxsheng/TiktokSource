package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.api.Tag;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15mD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20660615mD {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    @SerializedName("qr_url")
    public final String LIZJ;

    @SerializedName("image")
    public final ECUrlModel LIZLLL;

    @SerializedName("sub_title")
    public final String LJ;

    @SerializedName("channel_desc")
    public final String LJFF;

    @SerializedName("campaign")
    public final C20660815mF LJI;

    @SerializedName("price")
    public final C20661315mK LJII;

    @SerializedName("purchase_status")
    public final Integer LJIIIIZZ;

    @SerializedName("im_info")
    public final C20661515mM LJIIIZ;

    @SerializedName("benefit_desc")
    public final String LJIIJ;

    @SerializedName("share_template")
    public final String LJIIJJI;

    @SerializedName("badge_info")
    public final ECUrlModel LJIIL;

    @SerializedName("tags")
    public final ArrayList<Tag> LJIILIIL;

    @SerializedName("share_url")
    public final String LJIILJJIL;

    @SerializedName("detail_url")
    public final String LJIILL;

    @SerializedName("decision_url")
    public final String LJIILLIIL;

    @SerializedName("qr_meta_params")
    public final String LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20660615mD)) {
            return false;
        }
        C20660615mD c20660615mD = (C20660615mD) obj;
        return Intrinsics.areEqual(this.LIZ, c20660615mD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20660615mD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20660615mD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20660615mD.LIZLLL) && Intrinsics.areEqual(this.LJ, c20660615mD.LJ) && Intrinsics.areEqual(this.LJFF, c20660615mD.LJFF) && Intrinsics.areEqual(this.LJI, c20660615mD.LJI) && Intrinsics.areEqual(this.LJII, c20660615mD.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20660615mD.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20660615mD.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20660615mD.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20660615mD.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c20660615mD.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c20660615mD.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c20660615mD.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c20660615mD.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c20660615mD.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c20660615mD.LJIIZILJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        C20660815mF c20660815mF = this.LJI;
        int iHashCode7 = (iHashCode6 + (c20660815mF == null ? 0 : c20660815mF.hashCode())) * 31;
        C20661315mK c20661315mK = this.LJII;
        int iHashCode8 = (iHashCode7 + (c20661315mK == null ? 0 : c20661315mK.hashCode())) * 31;
        Integer num = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        C20661515mM c20661515mM = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c20661515mM == null ? 0 : c20661515mM.hashCode())) * 31;
        String str6 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        ArrayList<Tag> arrayList = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str8 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIZILJ;
        return iHashCode17 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        return "ProductData(title=" + this.LIZ + ", schema=" + this.LIZIZ + ", qrUrl=" + this.LIZJ + ", image=" + this.LIZLLL + ", subtitle=" + this.LJ + ", channelDesc=" + this.LJFF + ", campaign=" + this.LJI + ", price=" + this.LJII + ", purchaseStatus=" + this.LJIIIIZZ + ", imInfo=" + this.LJIIIZ + ", benefitDesc=" + this.LJIIJ + ", shareTemplate=" + this.LJIIJJI + ", badgeInfo=" + this.LJIIL + ", tags=" + this.LJIILIIL + ", shareUrl=" + this.LJIILJJIL + ", detailUrl=" + this.LJIILL + ", decisionUrl=" + this.LJIILLIIL + ", qrMetaParams=" + this.LJIIZILJ + ')';
    }

    public final ECUrlModel LIZ() {
        return this.LJIIL;
    }

    public final String LIZIZ() {
        return this.LJIIJ;
    }

    public final C20660815mF LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJIILL;
    }

    public final C20661515mM LJ() {
        return this.LJIIIZ;
    }

    public final ECUrlModel LJFF() {
        return this.LIZLLL;
    }

    public final C20661315mK LJI() {
        return this.LJII;
    }

    public final Integer LJII() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIZILJ;
    }

    public final String LJIIIZ() {
        return this.LIZJ;
    }

    public final String LJIIJ() {
        return this.LIZIZ;
    }

    public final String LJIIJJI() {
        return this.LJIIJJI;
    }

    public final String LJIIL() {
        return this.LJIILJJIL;
    }

    public final ArrayList<Tag> LJIILIIL() {
        return this.LJIILIIL;
    }

    public final String LJIILJJIL() {
        return this.LIZ;
    }

    public C20660615mD() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C20660615mD(String str, String str2, String str3, ECUrlModel eCUrlModel, String str4, String str5, C20660815mF c20660815mF, C20661315mK c20661315mK, Integer num, C20661515mM c20661515mM, String str6, String str7, ECUrlModel eCUrlModel2, ArrayList<Tag> arrayList, String str8, String str9, String str10, String str11) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = eCUrlModel;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = c20660815mF;
        this.LJII = c20661315mK;
        this.LJIIIIZZ = num;
        this.LJIIIZ = c20661515mM;
        this.LJIIJ = str6;
        this.LJIIJJI = str7;
        this.LJIIL = eCUrlModel2;
        this.LJIILIIL = arrayList;
        this.LJIILJJIL = str8;
        this.LJIILL = str9;
        this.LJIILLIIL = str10;
        this.LJIIZILJ = str11;
    }
}
