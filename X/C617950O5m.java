package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.UrlStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0O5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617950O5m {

    @SerializedName("evaluate_cover")
    public final UrlStruct LIZ;

    @SerializedName("cover_evaluate_type")
    public final Integer LIZIZ;

    @SerializedName("evaluate_problem_list")
    public final List<C617870O5e> LIZJ;

    @SerializedName("suggest_cover_list")
    public final C617940O5l LIZLLL;

    @SerializedName("evaluate_title")
    public final String LJ;

    @SerializedName("evaluate_desc")
    public final C0O5V LJFF;

    @SerializedName("show_type")
    public final Integer LJI;

    @SerializedName("suggest_content")
    public final String LJII;

    @SerializedName("model_score")
    public final JSONObject LJIIIIZZ;

    @SerializedName("status_code")
    public final Integer LJIIIZ;

    @SerializedName("status_msg")
    public final String LJIIJ;
    public transient String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C617950O5m)) {
            return false;
        }
        C617950O5m c617950O5m = (C617950O5m) obj;
        return Intrinsics.areEqual(this.LIZ, c617950O5m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c617950O5m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c617950O5m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c617950O5m.LIZLLL) && Intrinsics.areEqual(this.LJ, c617950O5m.LJ) && Intrinsics.areEqual(this.LJFF, c617950O5m.LJFF) && Intrinsics.areEqual(this.LJI, c617950O5m.LJI) && Intrinsics.areEqual(this.LJII, c617950O5m.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c617950O5m.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c617950O5m.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c617950O5m.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c617950O5m.LJIIJJI);
    }

    public final int hashCode() {
        UrlStruct urlStruct = this.LIZ;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<C617870O5e> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        C617940O5l c617940O5l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c617940O5l == null ? 0 : c617940O5l.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        C0O5V c0o5v = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c0o5v == null ? 0 : c0o5v.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        Integer num3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.LJIIJ;
        return ((iHashCode10 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJIIJJI.hashCode();
    }

    public final String toString() {
        return "CoverQualityResponse(diagnoseCover=" + this.LIZ + ", coverQualityType=" + this.LIZIZ + ", problemList=" + this.LIZJ + ", suggestCoverList=" + this.LIZLLL + ", diagnoseTitle=" + this.LJ + ", diagnoseDesc=" + this.LJFF + ", showType=" + this.LJI + ", conclusionTitle=" + this.LJII + ", modelScore=" + this.LJIIIIZZ + ", statusCode=" + this.LJIIIZ + ", statusMsg=" + this.LJIIJ + ", uploadCoverUri=" + this.LJIIJJI + ')';
    }

    public final String LIZ() {
        return this.LJII;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final UrlStruct LIZJ() {
        return this.LIZ;
    }

    public final C0O5V LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final JSONObject LJFF() {
        return this.LJIIIIZZ;
    }

    public final List<C617870O5e> LJI() {
        return this.LIZJ;
    }

    public final Integer LJII() {
        return this.LJI;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final C617940O5l LJIIIZ() {
        return this.LIZLLL;
    }

    public C617950O5m() {
        this(null, null, null, null, null, null, null, null, null, null, null, "");
    }

    public C617950O5m(UrlStruct urlStruct, Integer num, List<C617870O5e> list, C617940O5l c617940O5l, String str, C0O5V c0o5v, Integer num2, String str2, JSONObject jSONObject, Integer num3, String str3, String uploadCoverUri) {
        Intrinsics.checkNotNullParameter(uploadCoverUri, "uploadCoverUri");
        this.LIZ = urlStruct;
        this.LIZIZ = num;
        this.LIZJ = list;
        this.LIZLLL = c617940O5l;
        this.LJ = str;
        this.LJFF = c0o5v;
        this.LJI = num2;
        this.LJII = str2;
        this.LJIIIIZZ = jSONObject;
        this.LJIIIZ = num3;
        this.LJIIJ = str3;
        this.LJIIJJI = uploadCoverUri;
    }
}
