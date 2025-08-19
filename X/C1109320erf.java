package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0erf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109320erf {

    @SerializedName("task_id")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("confirm_button_text")
    public final String LIZJ;

    @SerializedName("cancel_button_text")
    public final String LIZLLL;

    @SerializedName("incentive_type")
    public final String LJ;

    @SerializedName("incentive_amount")
    public final String LJFF;

    @SerializedName("icon_url")
    public final String LJI;

    @SerializedName("tag")
    public final String LJII;

    @SerializedName("start_index")
    public final String LJIIIIZZ;

    @SerializedName("end_index")
    public final String LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1109320erf)) {
            return false;
        }
        C1109320erf c1109320erf = (C1109320erf) obj;
        return Intrinsics.areEqual(this.LIZ, c1109320erf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1109320erf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1109320erf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1109320erf.LIZLLL) && Intrinsics.areEqual(this.LJ, c1109320erf.LJ) && Intrinsics.areEqual(this.LJFF, c1109320erf.LJFF) && Intrinsics.areEqual(this.LJI, c1109320erf.LJI) && Intrinsics.areEqual(this.LJII, c1109320erf.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1109320erf.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1109320erf.LJIIIZ) && this.LJIIJ == c1109320erf.LJIIJ && this.LJIIJJI == c1109320erf.LJIIJJI;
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
        return ((((iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31) + this.LJIIJ) * 31) + this.LJIIJJI;
    }

    public final String toString() {
        return O.C("IncentiveContactShowInfo(taskId=", this.LIZ, ", title=", this.LIZIZ, ", confirmButtonText=", this.LIZJ, ", cancelButtonText=", this.LIZLLL, ", incentiveType=", this.LJ, ", incentiveAmount=", this.LJFF, ", iconUrl=", this.LJI, ", tag=", this.LJII, ", startIndex=", this.LJIIIIZZ, ", endIndex=", this.LJIIIZ, ", hasShownIncentiveTimes=", Integer.valueOf(this.LJIIJ), ", totalCanShowIncentiveTimes=", Integer.valueOf(this.LJIIJJI), ')');
    }

    public C1109320erf() {
        this("", "", "", "", "", "", "", "", "", "", 0, 0);
    }

    public final void LIZ(String str) {
        this.LIZ = str;
    }

    public C1109320erf(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2) {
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
        this.LJIIJ = i;
        this.LJIIJJI = i2;
    }
}
