package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Te, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19547911Te {

    @SerializedName("error_code")
    public final int LIZ;

    @SerializedName("os_version")
    public final String LIZIZ;

    @SerializedName("min_os_version")
    public final String LIZJ;

    @SerializedName("hm_os_version")
    public final String LIZLLL;

    @SerializedName("rom_name")
    public final String LJ;

    @SerializedName("rom_version")
    public final String LJFF;

    @SerializedName(Constants.PHONE_BRAND)
    public final String LJI;

    @SerializedName("device_model")
    public final String LJII;

    @SerializedName("strategy")
    public final int LJIIIIZZ;

    @SerializedName("count")
    public final int LJIIIZ;

    @SerializedName("time_window")
    public final int LJIIJ;

    @SerializedName("biz_scene")
    public final int LJIIJJI;

    @SerializedName("tip_info")
    public final String LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19547911Te)) {
            return false;
        }
        C19547911Te c19547911Te = (C19547911Te) obj;
        return this.LIZ == c19547911Te.LIZ && Intrinsics.areEqual(this.LIZIZ, c19547911Te.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19547911Te.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19547911Te.LIZLLL) && Intrinsics.areEqual(this.LJ, c19547911Te.LJ) && Intrinsics.areEqual(this.LJFF, c19547911Te.LJFF) && Intrinsics.areEqual(this.LJI, c19547911Te.LJI) && Intrinsics.areEqual(this.LJII, c19547911Te.LJII) && this.LJIIIIZZ == c19547911Te.LJIIIIZZ && this.LJIIIZ == c19547911Te.LJIIIZ && this.LJIIJ == c19547911Te.LJIIJ && this.LJIIJJI == c19547911Te.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c19547911Te.LJIIL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode7 = (((((((((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31;
        String str8 = this.LJIIL;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return O.C("DisasterRecoveryConfig(errorCode=", Integer.valueOf(this.LIZ), ", osVerson=", this.LIZIZ, ", minOSVersion=", this.LIZJ, ", hmOSVersion=", this.LIZLLL, ", romName=", this.LJ, ", romVersion=", this.LJFF, ", brandName=", this.LJI, ", deviceModel=", this.LJII, ", strategy=", Integer.valueOf(this.LJIIIIZZ), ", count=", Integer.valueOf(this.LJIIIZ), ", timeWindow=", Integer.valueOf(this.LJIIJ), ", bizScene=", Integer.valueOf(this.LJIIJJI), ", tipInfo=", this.LJIIL, ')');
    }

    public final int LIZ() {
        return this.LJIIJJI;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJ;
    }

    public final String LJIIIZ() {
        return this.LJFF;
    }

    public final int LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIJJI() {
        return this.LJIIJ;
    }

    public final String LJIIL() {
        return this.LJIIL;
    }

    public C19547911Te() {
        this(0, "", "", "", "", "", "", "", 0, 0, 0, 0, null);
    }

    public C19547911Te(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, int i3, int i4, int i5, String str8) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = i3;
        this.LJIIJ = i4;
        this.LJIIJJI = i5;
        this.LJIIL = str8;
    }
}
