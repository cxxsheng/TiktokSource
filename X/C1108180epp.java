package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0epp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108180epp {

    @SerializedName("fold_text")
    public final String LIZ;

    @SerializedName("text")
    public String LIZIZ;

    @SerializedName("click_action")
    public final C1103770eii LIZJ;

    @SerializedName("pic_url")
    public String LIZLLL;

    @SerializedName("lottie_url")
    public String LJ;

    @SerializedName("lottie_md5")
    public String LJFF;

    @SerializedName("fold_icon_url")
    public String LJI;

    @SerializedName("expand_icon_url")
    public String LJII;

    @SerializedName("lottie_play_type")
    public int LJIIIIZZ;

    @SerializedName("fold_after_time")
    public int LJIIIZ;

    @SerializedName("resource_type")
    public int LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1108180epp)) {
            return false;
        }
        C1108180epp c1108180epp = (C1108180epp) obj;
        return Intrinsics.areEqual(this.LIZ, c1108180epp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1108180epp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1108180epp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1108180epp.LIZLLL) && Intrinsics.areEqual(this.LJ, c1108180epp.LJ) && Intrinsics.areEqual(this.LJFF, c1108180epp.LJFF) && Intrinsics.areEqual(this.LJI, c1108180epp.LJI) && Intrinsics.areEqual(this.LJII, c1108180epp.LJII) && this.LJIIIIZZ == c1108180epp.LJIIIIZZ && this.LJIIIZ == c1108180epp.LJIIIZ && this.LJIIJ == c1108180epp.LJIIJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1103770eii c1103770eii = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1103770eii == null ? 0 : c1103770eii.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        return ((((((iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ;
    }

    public final String toString() {
        return "RunningFloatViewModel(foldText=" + this.LIZ + ", descText=" + this.LIZIZ + ", clickAction=" + this.LIZJ + ", picUrl=" + this.LIZLLL + ", lottieUrl=" + this.LJ + ", lottieMd5=" + this.LJFF + ", foldIconUrl=" + this.LJI + ", expandIconUrl=" + this.LJII + ", lottiePlayType=" + this.LJIIIIZZ + ", foldAfterTime=" + this.LJIIIZ + ", resourceType=" + this.LJIIJ + ')';
    }

    public final C1103770eii LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final int LIZLLL() {
        return this.LJIIIZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final int LJII() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIIZZ() {
        return this.LJ;
    }

    public final String LJIIIZ() {
        return this.LIZLLL;
    }

    public final int LJIIJ() {
        return this.LJIIJ;
    }

    public C1108180epp() {
        this(null, null, null, null, null, null, null, null, 0, 10, 0);
    }

    public C1108180epp(String str, String str2, C1103770eii c1103770eii, String str3, String str4, String str5, String str6, String str7, int i, int i2, int i3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1103770eii;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = i;
        this.LJIIIZ = i2;
        this.LJIIJ = i3;
    }
}
