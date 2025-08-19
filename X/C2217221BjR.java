package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217221BjR {

    @SerializedName("author")
    public final String LIZ;

    @SerializedName("category")
    public final String LIZIZ;

    @SerializedName("cover_url")
    public final String LIZJ;

    @SerializedName("desc")
    public final String LIZLLL;

    @SerializedName("favicon")
    public final String LJ;

    @SerializedName("name")
    public final String LJFF;

    @SerializedName("read_url")
    public final String LJI;

    @SerializedName("status")
    public final String LJII;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJIIIIZZ;

    @SerializedName("update_time")
    public final String LJIIIZ;

    @SerializedName("url")
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2217221BjR)) {
            return false;
        }
        C2217221BjR c2217221BjR = (C2217221BjR) obj;
        return Intrinsics.areEqual(this.LIZ, c2217221BjR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2217221BjR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2217221BjR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2217221BjR.LIZLLL) && Intrinsics.areEqual(this.LJ, c2217221BjR.LJ) && Intrinsics.areEqual(this.LJFF, c2217221BjR.LJFF) && Intrinsics.areEqual(this.LJI, c2217221BjR.LJI) && Intrinsics.areEqual(this.LJII, c2217221BjR.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2217221BjR.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2217221BjR.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2217221BjR.LJIIJ);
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
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIJ;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LJII;
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public C2217221BjR() {
        this("", "", "", "", "", "", "", "", "", "", "");
    }

    public C2217221BjR(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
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
        this.LJIIJ = str11;
    }
}
