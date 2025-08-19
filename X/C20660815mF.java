package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15mF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20660815mF {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("sub_title")
    public final String LIZIZ;

    @SerializedName("sub_titles")
    public final List<String> LIZJ;

    @SerializedName("end_time")
    public final Long LIZLLL;

    @SerializedName("status")
    public final Integer LJ;

    @SerializedName("background")
    public final ECUrlModel LJFF;

    @SerializedName("price_background")
    public final ECUrlModel LJI;

    @SerializedName("title_img")
    public final ECUrlModel LJII;

    @SerializedName("campaign_type")
    public final Integer LJIIIIZZ;

    @SerializedName("campaign_extra")
    public final C963820b4z LJIIIZ;

    @SerializedName("share_desc")
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20660815mF)) {
            return false;
        }
        C20660815mF c20660815mF = (C20660815mF) obj;
        return Intrinsics.areEqual(this.LIZ, c20660815mF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20660815mF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20660815mF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20660815mF.LIZLLL) && Intrinsics.areEqual(this.LJ, c20660815mF.LJ) && Intrinsics.areEqual(this.LJFF, c20660815mF.LJFF) && Intrinsics.areEqual(this.LJI, c20660815mF.LJI) && Intrinsics.areEqual(this.LJII, c20660815mF.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20660815mF.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20660815mF.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20660815mF.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LJFF;
        int iHashCode6 = (iHashCode5 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        ECUrlModel eCUrlModel3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (eCUrlModel3 == null ? 0 : eCUrlModel3.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        C963820b4z c963820b4z = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c963820b4z == null ? 0 : c963820b4z.hashCode())) * 31;
        String str3 = this.LJIIJ;
        return iHashCode10 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "Campaign(title=" + this.LIZ + ", subTitle=" + this.LIZIZ + ", subTitles=" + this.LIZJ + ", endTime=" + this.LIZLLL + ", status=" + this.LJ + ", background=" + this.LJFF + ", priceBackground=" + this.LJI + ", titleImg=" + this.LJII + ", campaignType=" + this.LJIIIIZZ + ", campaignExtra=" + this.LJIIIZ + ", shareDesc=" + this.LJIIJ + ')';
    }

    public final ECUrlModel LIZ() {
        return this.LJFF;
    }

    public final C963820b4z LIZIZ() {
        return this.LJIIIZ;
    }

    public final Integer LIZJ() {
        return this.LJIIIIZZ;
    }

    public final Long LIZLLL() {
        return this.LIZLLL;
    }

    public final ECUrlModel LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LJIIJ;
    }

    public final Integer LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final List<String> LJIIIIZZ() {
        return this.LIZJ;
    }

    public final String LJIIIZ() {
        return this.LIZ;
    }

    public final ECUrlModel LJIIJ() {
        return this.LJII;
    }

    public C20660815mF() {
        this("", "", null, null, null, null, null, null, 0, null, null);
    }

    public C20660815mF(String str, String str2, List<String> list, Long l, Integer num, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, ECUrlModel eCUrlModel3, Integer num2, C963820b4z c963820b4z, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = l;
        this.LJ = num;
        this.LJFF = eCUrlModel;
        this.LJI = eCUrlModel2;
        this.LJII = eCUrlModel3;
        this.LJIIIIZZ = num2;
        this.LJIIIZ = c963820b4z;
        this.LJIIJ = str3;
    }
}
