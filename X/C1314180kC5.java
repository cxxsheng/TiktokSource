package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kC5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314180kC5 {

    @SerializedName("teen_creation_show_entrance")
    public final boolean LIZ;

    @SerializedName("teen_creation_max_recording_duration")
    public final long LIZIZ;

    @SerializedName("teen_creation_recognition_retry_duration")
    public final long LIZJ;

    @SerializedName("teen_creation_recognition_max_count")
    public final int LIZLLL;

    @SerializedName("teen_creation_recognition_effectid_test")
    public final String LJ;

    @SerializedName("teen_creation_recognition_effectid")
    public final String LJFF;

    @SerializedName("teen_creation_ar_effectid_test")
    public final String LJI;

    @SerializedName("teen_creation_ar_effectid")
    public final String LJII;

    @SerializedName("teen_creation_ar_fix_effectid_test")
    public final String LJIIIIZZ;

    @SerializedName("teen_creation_ar_fix_effectid")
    public final String LJIIIZ;

    @SerializedName("teen_creation_ar_scroll_effectid_test")
    public final String LJIIJ;

    @SerializedName("teen_creation_ar_scroll_effectid")
    public final String LJIIJJI;

    @SerializedName("teen_creation_show_info_sticker")
    public final boolean LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1314180kC5)) {
            return false;
        }
        C1314180kC5 c1314180kC5 = (C1314180kC5) obj;
        return this.LIZ == c1314180kC5.LIZ && this.LIZIZ == c1314180kC5.LIZIZ && this.LIZJ == c1314180kC5.LIZJ && this.LIZLLL == c1314180kC5.LIZLLL && Intrinsics.areEqual(this.LJ, c1314180kC5.LJ) && Intrinsics.areEqual(this.LJFF, c1314180kC5.LJFF) && Intrinsics.areEqual(this.LJI, c1314180kC5.LJI) && Intrinsics.areEqual(this.LJII, c1314180kC5.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1314180kC5.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1314180kC5.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1314180kC5.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1314180kC5.LJIIJJI) && this.LJIIL == c1314180kC5.LJIIL;
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i3 = (((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJJI;
        return ((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + (this.LJIIL ? 1231 : 1237);
    }

    public final String toString() {
        return O.C("TeenCreationSettingsModel(enable=", Boolean.valueOf(this.LIZ), ", maxRecordingDuration=", Long.valueOf(this.LIZIZ), ", recognitionRetryDuration=", Long.valueOf(this.LIZJ), ", recognitionMaxCount=", Integer.valueOf(this.LIZLLL), ", recognitionEffectIdTest=", this.LJ, ", recognitionEffectId=", this.LJFF, ", shenbiEffectIdTest=", this.LJI, ", shenbiEffectId=", this.LJII, ", shenbiFixButtonEffectIdTest=", this.LJIIIIZZ, ", shenbiFixButtonEffectId=", this.LJIIIZ, ", shenbiScrollButtonEffectIdTest=", this.LJIIJ, ", shenbiScrollButtonEffectId=", this.LJIIJJI, ", showInfoSticker=", Boolean.valueOf(this.LJIIL), ')');
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJIIL;
    }

    public C1314180kC5() {
        this(false, 60000L, 1000L, 3, "6781876", "6781877", "6781716", "6781717", "2616079", "2616080", "2616097", "2616098", true);
    }

    public C1314180kC5(boolean z, long j, long j2, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = str7;
        this.LJIIJJI = str8;
        this.LJIIL = z2;
    }
}
