package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211140hVt {

    @SerializedName("doc_id")
    public String LIZ;

    @SerializedName("rank")
    public Integer LIZIZ;

    @SerializedName("doc_type")
    public String LIZJ;

    @SerializedName("page")
    public Integer LIZLLL;

    @SerializedName("ala_src")
    public String LJ;

    @SerializedName("show_time")
    public Integer LJFF;

    @SerializedName("show_status")
    public Integer LJI;

    @SerializedName("is_single_column")
    public Integer LJII;

    @SerializedName("list_item_id")
    public String LJIIIIZZ;

    @SerializedName("card_type_name")
    public String LJIIIZ;

    @SerializedName("native_or_lynx")
    public Integer LJIIJ;

    @SerializedName("parent_doc_id")
    public String LJIIJJI;

    @SerializedName("card_name")
    public String LJIIL;

    @SerializedName("rendered")
    public Boolean LJIILIIL;

    @SerializedName("social_status")
    public Integer LJIILJJIL;

    @SerializedName("impression_server_log")
    public JsonObject LJIILL;
    public transient String LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1211140hVt)) {
            return false;
        }
        C1211140hVt c1211140hVt = (C1211140hVt) obj;
        return Intrinsics.areEqual(this.LIZ, c1211140hVt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1211140hVt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1211140hVt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1211140hVt.LIZLLL) && Intrinsics.areEqual(this.LJ, c1211140hVt.LJ) && Intrinsics.areEqual(this.LJFF, c1211140hVt.LJFF) && Intrinsics.areEqual(this.LJI, c1211140hVt.LJI) && Intrinsics.areEqual(this.LJII, c1211140hVt.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1211140hVt.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1211140hVt.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1211140hVt.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1211140hVt.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1211140hVt.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1211140hVt.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1211140hVt.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1211140hVt.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1211140hVt.LJIILLIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num6 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str6 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num7 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (num7 == null ? 0 : num7.hashCode())) * 31;
        JsonObject jsonObject = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        String str8 = this.LJIILLIIL;
        return iHashCode16 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "SearchGeneralCardFeatureInfo(docId=" + this.LIZ + ", rank=" + this.LIZIZ + ", docType=" + this.LIZJ + ", page=" + this.LIZLLL + ", alaSrc=" + this.LJ + ", showTime=" + this.LJFF + ", showStatus=" + this.LJI + ", isSingleColumn=" + this.LJII + ", listItemId=" + this.LJIIIIZZ + ", cardTypeName=" + this.LJIIIZ + ", nativeOrLynx=" + this.LJIIJ + ", parentDocId=" + this.LJIIJJI + ", cardName=" + this.LJIIL + ", rendered=" + this.LJIILIIL + ", socialStatus=" + this.LJIILJJIL + ", impressionServerLog=" + this.LJIILL + ", visibleStatus=" + this.LJIILLIIL + ')';
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public C1211140hVt() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final JSONObject LJIJ() {
        Object objCreateFailure;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("doc_id", this.LIZ);
            jSONObject.put("rank", this.LIZIZ);
            jSONObject.put("doc_type", this.LIZJ);
            jSONObject.put("page", this.LIZLLL);
            jSONObject.put("ala_src", this.LJ);
            jSONObject.put("show_time", this.LJFF);
            jSONObject.put("show_status", this.LJI);
            jSONObject.put("is_single_column", this.LJII);
            jSONObject.put("list_item_id", this.LJIIIIZZ);
            jSONObject.put("card_type_name", this.LJIIIZ);
            jSONObject.put("native_or_lynx", this.LJIIJ);
            jSONObject.put("parent_doc_id", this.LJIIJJI);
            jSONObject.put("card_name", this.LJIIL);
            objCreateFailure = jSONObject.put("rendered", this.LJIILIIL);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.sma.fea4.mo.sea275", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }

    public final void LIZJ(String str) {
        this.LJ = str;
    }

    public final void LIZLLL(String str) {
        this.LJIIL = str;
    }

    public final void LJ(String str) {
        this.LJIIIZ = str;
    }

    public final void LJFF(String str) {
        this.LIZ = str;
    }

    public final void LJI(String str) {
        this.LIZJ = str;
    }

    public final void LJII(JsonObject jsonObject) {
        this.LJIILL = jsonObject;
    }

    public final void LJIIIIZZ(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIIIZ(Integer num) {
        this.LJIIJ = num;
    }

    public final void LJIIJ(Integer num) {
        this.LIZLLL = num;
    }

    public final void LJIIJJI(String str) {
        this.LJIIJJI = str;
    }

    public final void LJIIL(Integer num) {
        this.LIZIZ = num;
    }

    public final void LJIILIIL(Boolean bool) {
        this.LJIILIIL = bool;
    }

    public final void LJIILJJIL(Integer num) {
        this.LJI = num;
    }

    public final void LJIILL(Integer num) {
        this.LJFF = num;
    }

    public final void LJIILLIIL(Integer num) {
        this.LJII = num;
    }

    public final void LJIIZILJ(Integer num) {
        this.LJIILJJIL = num;
    }

    public C1211140hVt(String str, Integer num, String str2, Integer num2, String str3, Integer num3, Integer num4, Integer num5, String str4, String str5, Integer num6, String str6, String str7, Boolean bool, Integer num7, JsonObject jsonObject, String str8) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = num2;
        this.LJ = str3;
        this.LJFF = num3;
        this.LJI = num4;
        this.LJII = num5;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = num6;
        this.LJIIJJI = str6;
        this.LJIIL = str7;
        this.LJIILIIL = bool;
        this.LJIILJJIL = num7;
        this.LJIILL = jsonObject;
        this.LJIILLIIL = str8;
    }
}
