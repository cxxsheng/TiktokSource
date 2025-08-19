package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.core.BeautyCategoryGender;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391920mDT {

    @SerializedName("ab_group")
    public final String LIZ;

    @SerializedName("region_1")
    public final boolean LIZIZ;

    @SerializedName("region_2")
    public final boolean LIZJ;

    @SerializedName("region_3")
    public final boolean LIZLLL;

    @SerializedName("gender")
    public final String LJ;

    @SerializedName("default")
    public final boolean LJFF;

    @SerializedName("exclusive")
    public final boolean LJI;

    @SerializedName("categoryid")
    public final String LJII;

    @SerializedName("parentid")
    public final String LJIIIIZZ;

    @SerializedName("Primary_panel_icon")
    public final String LJIIIZ;

    @SerializedName("Primary_panel_name")
    public final String LJIIJ;

    @SerializedName("category_default")
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1391920mDT)) {
            return false;
        }
        C1391920mDT c1391920mDT = (C1391920mDT) obj;
        return Intrinsics.areEqual(this.LIZ, c1391920mDT.LIZ) && this.LIZIZ == c1391920mDT.LIZIZ && this.LIZJ == c1391920mDT.LIZJ && this.LIZLLL == c1391920mDT.LIZLLL && Intrinsics.areEqual(this.LJ, c1391920mDT.LJ) && this.LJFF == c1391920mDT.LJFF && this.LJI == c1391920mDT.LJI && Intrinsics.areEqual(this.LJII, c1391920mDT.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1391920mDT.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1391920mDT.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1391920mDT.LJIIJ) && this.LJIIJJI == c1391920mDT.LJIIJJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str3 = this.LJII;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJ;
        return ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return O.C("CXCategoryBeautyExtra(abGroup=", this.LIZ, ", regionD=", Boolean.valueOf(this.LIZIZ), ", regionT=", Boolean.valueOf(this.LIZJ), ", regionM=", Boolean.valueOf(this.LIZLLL), ", panelType=", this.LJ, ", default=", Boolean.valueOf(this.LJFF), ", exclusive=", Boolean.valueOf(this.LJI), ", categoryId=", this.LJII, ", parentId=", this.LJIIIIZZ, ", primaryPanelIcon=", this.LJIIIZ, ", primaryPanelName=", this.LJIIJ, ", categoryDefault=", Boolean.valueOf(this.LJIIJJI), ')');
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LJIIJ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LIZJ;
    }

    public C1391920mDT() {
        this(ProfileManager.VERSION, false, false, false, BeautyCategoryGender.MALE.getFlag(), false, false, "", "", "", "", false);
    }

    public C1391920mDT(String str, boolean z, boolean z2, boolean z3, String str2, boolean z4, boolean z5, String str3, String str4, String str5, String str6, boolean z6) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = str2;
        this.LJFF = z4;
        this.LJI = z5;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = str6;
        this.LJIIJJI = z6;
    }
}
