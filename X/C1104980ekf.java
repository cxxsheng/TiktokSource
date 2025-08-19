package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104980ekf {
    public String LIZ;

    @SerializedName("task_id")
    public String LIZIZ;

    @SerializedName("task_token")
    public String LIZJ;

    @SerializedName("feed_icon_url")
    public String LIZLLL;

    @SerializedName("share_icon_url")
    public String LJ;

    @SerializedName("share_icon_text")
    public String LJFF;

    @SerializedName("share_capsule")
    public C1104430ejm LJI;

    @SerializedName("schema")
    public final String LJII;

    @SerializedName("activity_id")
    public String LJIIIIZZ;

    @SerializedName("style")
    public String LJIIIZ;

    @SerializedName("task_status")
    public int LJIIJ;

    @SerializedName("dark_share_icon_url")
    public String LJIIJJI;
    public C1104420ejl LJIIL;
    public String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104980ekf)) {
            return false;
        }
        C1104980ekf c1104980ekf = (C1104980ekf) obj;
        return Intrinsics.areEqual(this.LIZ, c1104980ekf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104980ekf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104980ekf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1104980ekf.LIZLLL) && Intrinsics.areEqual(this.LJ, c1104980ekf.LJ) && Intrinsics.areEqual(this.LJFF, c1104980ekf.LJFF) && Intrinsics.areEqual(this.LJI, c1104980ekf.LJI) && Intrinsics.areEqual(this.LJII, c1104980ekf.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1104980ekf.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1104980ekf.LJIIIZ) && this.LJIIJ == c1104980ekf.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1104980ekf.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1104980ekf.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1104980ekf.LJIILIIL);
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
        C1104430ejm c1104430ejm = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1104430ejm == null ? 0 : c1104430ejm.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIZ;
        int iHashCode10 = (((iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.LJIIJ) * 31;
        String str10 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        C1104420ejl c1104420ejl = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (c1104420ejl == null ? 0 : c1104420ejl.hashCode())) * 31;
        String str11 = this.LJIILIIL;
        return iHashCode12 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        return "ShareVideoTask(uniqueId=" + this.LIZ + ", taskId=" + this.LIZIZ + ", taskToken=" + this.LIZJ + ", feedIconUrl=" + this.LIZLLL + ", shareIconUrl=" + this.LJ + ", shareIconText=" + this.LJFF + ", shareCapsule=" + this.LJI + ", schemaString=" + this.LJII + ", activityId=" + this.LJIIIIZZ + ", style=" + this.LJIIIZ + ", taskStatus=" + this.LJIIJ + ", darkShareIconUrl=" + this.LJIIJJI + ", countDownRule=" + this.LJIIL + ", extra=" + this.LJIILIIL + ')';
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZIZ() {
        return this.LJIIJJI;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final C1104430ejm LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LJIIIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final int LJIIIZ() {
        return this.LJIIJ;
    }

    public final String LJIIJ() {
        return this.LIZJ;
    }

    public C1104980ekf() {
        this(null, "", "", "", "", "", null, null, "f_plan", "", 0, "", null, null);
    }

    public final void LJIIJJI(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIIL(String str) {
        this.LJIIJJI = str;
    }

    public final void LJIILIIL(String str) {
        this.LIZLLL = str;
    }

    public final void LJIILJJIL(C1104430ejm c1104430ejm) {
        this.LJI = c1104430ejm;
    }

    public final void LJIILL(String str) {
        this.LJFF = str;
    }

    public final void LJIILLIIL(String str) {
        this.LJ = str;
    }

    public final void LJIIZILJ(String str) {
        this.LJIIIZ = str;
    }

    public final void LJIJ(String str) {
        this.LIZIZ = str;
    }

    public final void LJIJI(int i) {
        this.LJIIJ = i;
    }

    public final void LJIJJ(String str) {
        this.LIZJ = str;
    }

    public C1104980ekf(String str, String str2, String str3, String str4, String str5, String str6, C1104430ejm c1104430ejm, String str7, String str8, String str9, int i, String str10, C1104420ejl c1104420ejl, String str11) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = c1104430ejm;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = str9;
        this.LJIIJ = i;
        this.LJIIJJI = str10;
        this.LJIIL = c1104420ejl;
        this.LJIILIIL = str11;
    }
}
