package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bI8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971970bI8 {

    @SerializedName("uid")
    public final long LIZ;

    @SerializedName("user_name")
    public final String LIZIZ;

    @SerializedName("avatar")
    public final String LIZJ;

    @SerializedName("gender")
    public final String LIZLLL;

    @SerializedName("desc")
    public final String LJ;

    @SerializedName("birthday")
    public final String LJFF;

    @SerializedName("city")
    public final String LJI;

    @SerializedName("age")
    public final String LJII;

    @SerializedName("zodiac")
    public final String LJIIIIZZ;

    @SerializedName("cn_zodiac")
    public final String LJIIIZ;

    @SerializedName("school_name")
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C971970bI8)) {
            return false;
        }
        C971970bI8 c971970bI8 = (C971970bI8) obj;
        return this.LIZ == c971970bI8.LIZ && Intrinsics.areEqual(this.LIZIZ, c971970bI8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c971970bI8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c971970bI8.LIZLLL) && Intrinsics.areEqual(this.LJ, c971970bI8.LJ) && Intrinsics.areEqual(this.LJFF, c971970bI8.LJFF) && Intrinsics.areEqual(this.LJI, c971970bI8.LJI) && Intrinsics.areEqual(this.LJII, c971970bI8.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c971970bI8.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c971970bI8.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c971970bI8.LJIIJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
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
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIJ;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        return O.C("MediaUserInfo(uid=", Long.valueOf(this.LIZ), ", userName=", this.LIZIZ, ", avatar=", this.LIZJ, ", gender=", this.LIZLLL, ", desc=", this.LJ, ", birthday=", this.LJFF, ", city=", this.LJI, ", age=", this.LJII, ", zodiac=", this.LJIIIIZZ, ", cnZodiac=", this.LJIIIZ, ", schoolName=", this.LJIIJ, ')');
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C971970bI8() {
        this(-1L, "", "", "", "", "", "", "", "", "", "");
    }

    public C971970bI8(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = str9;
        this.LJIIJ = str10;
    }
}
