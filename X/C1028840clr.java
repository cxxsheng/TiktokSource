package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0clr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028840clr {

    @SerializedName("aweme_id")
    public final String LIZ;

    @SerializedName("product_id")
    public final String LIZIZ;

    @SerializedName("is_show")
    public final boolean LIZJ;

    @SerializedName("buried_point")
    public final String LIZLLL;

    @SerializedName("anchor_plan")
    public final int LJ;

    @SerializedName("anchor_style")
    public final int LJFF;

    @SerializedName("card_left_top_bg")
    public final String LJI;

    @SerializedName("title_white")
    public final String LJII;

    @SerializedName("title_black")
    public final String LJIIIIZZ;

    @SerializedName("anchor_color_white")
    public final boolean LJIIIZ;

    @SerializedName("after_millisecond")
    public final int LJIIJ;

    @SerializedName("card_text_detail")
    public final C1030100cnt LJIIJJI;

    @SerializedName("allowance_info")
    public final C810502zM LJIIL;

    @SerializedName("anchor_with_inner_flow")
    public final C899703Wu LJIILIIL;

    @SerializedName("without_close_button")
    public final boolean LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1028840clr)) {
            return false;
        }
        C1028840clr c1028840clr = (C1028840clr) obj;
        return Intrinsics.areEqual(this.LIZ, c1028840clr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1028840clr.LIZIZ) && this.LIZJ == c1028840clr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1028840clr.LIZLLL) && this.LJ == c1028840clr.LJ && this.LJFF == c1028840clr.LJFF && Intrinsics.areEqual(this.LJI, c1028840clr.LJI) && Intrinsics.areEqual(this.LJII, c1028840clr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1028840clr.LJIIIIZZ) && this.LJIIIZ == c1028840clr.LJIIIZ && this.LJIIJ == c1028840clr.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1028840clr.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1028840clr.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1028840clr.LJIILIIL) && this.LJIILJJIL == c1028840clr.LJIILJJIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        String str4 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode6 = (((((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ) * 31;
        C1030100cnt c1030100cnt = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (c1030100cnt == null ? 0 : c1030100cnt.hashCode())) * 31;
        C810502zM c810502zM = this.LJIIL;
        int iHashCode8 = (iHashCode7 + (c810502zM == null ? 0 : c810502zM.hashCode())) * 31;
        C899703Wu c899703Wu = this.LJIILIIL;
        return ((iHashCode8 + (c899703Wu != null ? c899703Wu.hashCode() : 0)) * 31) + (this.LJIILJJIL ? 1231 : 1237);
    }

    public final String toString() {
        return "CardInfo(aid=" + this.LIZ + ", productId=" + this.LIZIZ + ", isShow=" + this.LIZJ + ", buriedPoint=" + this.LIZLLL + ", anchorPlan=" + this.LJ + ", anchorStyle=" + this.LJFF + ", leftTopBgUrl=" + this.LJI + ", titleWhite=" + this.LJII + ", titleBlack=" + this.LJIIIIZZ + ", anchorWhite=" + this.LJIIIZ + ", afterMillisecond=" + this.LJIIJ + ", cardTextDetail=" + this.LJIIJJI + ", allowanceInfo=" + this.LJIIL + ", anchorWithInnerFlow=" + this.LJIILIIL + ", withoutCloseButton=" + this.LJIILJJIL + ')';
    }

    public final int LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final C1030100cnt LIZJ() {
        return this.LJIIJJI;
    }

    public final boolean LJFF() {
        if (this.LJFF == 4) {
            return true;
        }
        return false;
    }

    public C1028840clr() {
        this(null, null, false, null, 0, 0, null, null, null, false, 0, null, null, null, false);
    }

    public final boolean LJ() {
        Integer numLIZ;
        C810502zM c810502zM = this.LJIIL;
        if (c810502zM == null || (numLIZ = c810502zM.LIZ()) == null || numLIZ.intValue() <= 0) {
            return false;
        }
        return true;
    }

    public final boolean LJI() {
        if (this.LJFF == 7 && this.LJ == 1 && LJ()) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        C810502zM c810502zM;
        Integer numLIZ;
        if (!LJFF() || (c810502zM = this.LJIIL) == null || (numLIZ = c810502zM.LIZ()) == null || numLIZ.intValue() <= 0) {
            return false;
        }
        return true;
    }

    public final String LIZLLL() {
        boolean z;
        Object objCreateFailure;
        String str = this.LIZLLL;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Object obj = "";
        if (z) {
            return "";
        }
        try {
            objCreateFailure = new JSONObject(this.LIZLLL).optString("coupon_info", "");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gro48.mo.car38", "gcou1i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public C1028840clr(String str, String str2, boolean z, String str3, int i, int i2, String str4, String str5, String str6, boolean z2, int i3, C1030100cnt c1030100cnt, C810502zM c810502zM, C899703Wu c899703Wu, boolean z3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = str3;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = z2;
        this.LJIIJ = i3;
        this.LJIIJJI = c1030100cnt;
        this.LJIIL = c810502zM;
        this.LJIILIIL = c899703Wu;
        this.LJIILJJIL = z3;
    }
}
