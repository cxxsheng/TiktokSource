package X;

import android.net.Uri;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECAdLogParams;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.shopping.api.IVideoZoomController;
import com.bytedance.android.shopping.api.anchorv3.ECAwemeItemInfo;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECLubanData;
import com.bytedance.android.shopping.api.anchorv3.ECProductDetailPageShowStyle;
import com.bytedance.android.shopping.api.anchorv3.ECProductInfo;
import com.bytedance.android.shopping.api.anchorv3.ECShareFission;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D2b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336780D2b {
    public static final C317610CQi LJJI = new Object() { // from class: X.0CQi
    };
    public final ECProductInfo LIZ;
    public final ECAwemeItemInfo LIZIZ;
    public final JSONObject LIZJ;
    public final ECAdLogExtra LIZLLL;
    public final ECBoltParam LJ;
    public final String LJFF;
    public final String LJI;
    public final ECProductDetailPageShowStyle LJII;
    public final ECLubanData LJIIIIZZ;
    public final ECLogExtraData LJIIIZ;
    public final JSONObject LJIIJ;
    public final ECUIParam LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final Boolean LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final IVideoZoomController LJIJ;
    public final String LJIJI;
    public final ECShareFission LJIJJ;
    public final ECAdLogParams LJIJJLI;
    public final Uri LJIL;
    public final String LJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C336780D2b)) {
            return false;
        }
        C336780D2b c336780D2b = (C336780D2b) obj;
        return Intrinsics.areEqual(this.LIZ, c336780D2b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c336780D2b.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c336780D2b.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c336780D2b.LIZLLL) && Intrinsics.areEqual(this.LJ, c336780D2b.LJ) && Intrinsics.areEqual(this.LJFF, c336780D2b.LJFF) && Intrinsics.areEqual(this.LJI, c336780D2b.LJI) && Intrinsics.areEqual(this.LJII, c336780D2b.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c336780D2b.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c336780D2b.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c336780D2b.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c336780D2b.LJIIJJI) && this.LJIIL == c336780D2b.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c336780D2b.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c336780D2b.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c336780D2b.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c336780D2b.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c336780D2b.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c336780D2b.LJIJ) && Intrinsics.areEqual(this.LJIJI, c336780D2b.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c336780D2b.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c336780D2b.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c336780D2b.LJIL) && Intrinsics.areEqual(this.LJJ, c336780D2b.LJJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        ECAdLogExtra eCAdLogExtra = this.LIZLLL;
        int iHashCode2 = (iHashCode + (eCAdLogExtra == null ? 0 : eCAdLogExtra.hashCode())) * 31;
        ECBoltParam eCBoltParam = this.LJ;
        int iHashCode3 = (iHashCode2 + (eCBoltParam == null ? 0 : eCBoltParam.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJII.hashCode()) * 31;
        ECLubanData eCLubanData = this.LJIIIIZZ;
        int iHashCode6 = (((iHashCode5 + (eCLubanData == null ? 0 : eCLubanData.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31;
        JSONObject jSONObject = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        ECUIParam eCUIParam = this.LJIIJJI;
        int iHashCode8 = (((iHashCode7 + (eCUIParam == null ? 0 : eCUIParam.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        String str3 = this.LJIILIIL;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIILJJIL;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.LJIILL;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.LJIILLIIL;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIZILJ;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        IVideoZoomController iVideoZoomController = this.LJIJ;
        int iHashCode14 = (iHashCode13 + (iVideoZoomController == null ? 0 : iVideoZoomController.hashCode())) * 31;
        String str7 = this.LJIJI;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ECShareFission eCShareFission = this.LJIJJ;
        int iHashCode16 = (iHashCode15 + (eCShareFission == null ? 0 : eCShareFission.hashCode())) * 31;
        ECAdLogParams eCAdLogParams = this.LJIJJLI;
        int iHashCode17 = (iHashCode16 + (eCAdLogParams == null ? 0 : eCAdLogParams.hashCode())) * 31;
        Uri uri = this.LJIL;
        int iHashCode18 = (iHashCode17 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str8 = this.LJJ;
        return iHashCode18 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "AnchorV3StarterParamSnapshot(productInfo=" + this.LIZ + ", awemeInfo=" + this.LIZIZ + ", metaParam=" + this.LIZJ + ", adLogExtra=" + this.LIZLLL + ", boltParam=" + this.LJ + ", entranceInfoString=" + this.LJFF + ", isReceptor=" + this.LJI + ", detailPageStyle=" + this.LJII + ", lubanData=" + this.LJIIIIZZ + ", logExtraData=" + this.LJIIIZ + ", requestAdditions=" + this.LJIIJ + ", uiParam=" + this.LJIIJJI + ", activityWillFinish=" + this.LJIIL + ", roomId=" + this.LJIILIIL + ", userAddressId=" + this.LJIILJJIL + ", isFromVideo=" + this.LJIILL + ", adUiControlParams=" + this.LJIILLIIL + ", domainParams=" + this.LJIIZILJ + ", videoZoomController=" + this.LJIJ + ", maskColor=" + this.LJIJI + ", ecShareFission=" + this.LJIJJ + ", adLogParams=" + this.LJIJJLI + ", originSchema=" + this.LJIL + ", sourceBtmToken=" + this.LJJ + ')';
    }

    public C336780D2b(ECProductInfo productInfo, ECAwemeItemInfo awemeInfo, JSONObject metaParam, ECAdLogExtra eCAdLogExtra, ECBoltParam eCBoltParam, String str, String str2, ECProductDetailPageShowStyle detailPageStyle, ECLubanData eCLubanData, ECLogExtraData logExtraData, JSONObject jSONObject, ECUIParam eCUIParam, boolean z, String str3, String str4, Boolean bool, String str5, String str6, String str7, ECShareFission eCShareFission, ECAdLogParams eCAdLogParams, Uri uri, String str8) {
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        Intrinsics.checkNotNullParameter(awemeInfo, "awemeInfo");
        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
        Intrinsics.checkNotNullParameter(detailPageStyle, "detailPageStyle");
        Intrinsics.checkNotNullParameter(logExtraData, "logExtraData");
        this.LIZ = productInfo;
        this.LIZIZ = awemeInfo;
        this.LIZJ = metaParam;
        this.LIZLLL = eCAdLogExtra;
        this.LJ = eCBoltParam;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = detailPageStyle;
        this.LJIIIIZZ = eCLubanData;
        this.LJIIIZ = logExtraData;
        this.LJIIJ = jSONObject;
        this.LJIIJJI = eCUIParam;
        this.LJIIL = z;
        this.LJIILIIL = str3;
        this.LJIILJJIL = str4;
        this.LJIILL = bool;
        this.LJIILLIIL = str5;
        this.LJIIZILJ = str6;
        this.LJIJ = null;
        this.LJIJI = str7;
        this.LJIJJ = eCShareFission;
        this.LJIJJLI = eCAdLogParams;
        this.LJIL = uri;
        this.LJJ = str8;
    }
}
