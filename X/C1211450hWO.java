package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hWO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211450hWO {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("desc")
    public String LIZIZ;

    @SerializedName("share_link_desc")
    public String LIZJ;

    @SerializedName("im_msg_schema")
    public final String LIZLLL;

    @SerializedName("in_house_link")
    public final String LJ;

    @SerializedName("screen_shot_link")
    public final String LJFF;

    @SerializedName("share_link")
    public String LJI;

    @SerializedName("post_link")
    public String LJII;

    @SerializedName("qr_code_link")
    public String LJIIIIZZ;

    @SerializedName("hash_code")
    public String LJIIIZ;

    @SerializedName("anchor_info")
    public C1210760hVH LJIIJ;

    @SerializedName("log_id")
    public String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1211450hWO)) {
            return false;
        }
        C1211450hWO c1211450hWO = (C1211450hWO) obj;
        return Intrinsics.areEqual(this.LIZ, c1211450hWO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1211450hWO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1211450hWO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1211450hWO.LIZLLL) && Intrinsics.areEqual(this.LJ, c1211450hWO.LJ) && Intrinsics.areEqual(this.LJFF, c1211450hWO.LJFF) && Intrinsics.areEqual(this.LJI, c1211450hWO.LJI) && Intrinsics.areEqual(this.LJII, c1211450hWO.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1211450hWO.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1211450hWO.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1211450hWO.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1211450hWO.LJIIJJI);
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
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        C1210760hVH c1210760hVH = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (c1210760hVH == null ? 0 : c1210760hVH.hashCode())) * 31;
        String str11 = this.LJIIJJI;
        return iHashCode11 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        return "SearchAiShareInfo(title=" + this.LIZ + ", desc=" + this.LIZIZ + ", shareLinkDesc=" + this.LIZJ + ", imMsgSchema=" + this.LIZLLL + ", inHouseLink=" + this.LJ + ", screenShotLink=" + this.LJFF + ", shareLink=" + this.LJI + ", postLink=" + this.LJII + ", qrCodeLink=" + this.LJIIIIZZ + ", searchHash=" + this.LJIIIZ + ", anchorInfo=" + this.LJIIJ + ", logId=" + this.LJIIJJI + ')';
    }

    public final C1210760hVH LIZ() {
        return this.LJIIJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJIIJJI;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJIIIIZZ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJIIIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJI;
    }

    public final String LJIIIZ() {
        return this.LIZJ;
    }

    public final String LJIIJ() {
        return this.LIZ;
    }

    public C1211450hWO() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void LJIIJJI(String str) {
        this.LJI = str;
    }

    public C1211450hWO(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, C1210760hVH c1210760hVH, String str11) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str10;
        this.LJIIJ = c1210760hVH;
        this.LJIIJJI = str11;
    }
}
