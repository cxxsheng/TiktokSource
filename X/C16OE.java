package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16OE, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16OE {

    @SerializedName("ignore_gecko_id_check")
    public final Boolean LIZ;

    @SerializedName("bundle")
    public final String LIZIZ;

    @SerializedName("url")
    public final String LIZJ;

    @SerializedName("gecko_id")
    public final String LIZLLL;

    @SerializedName("channel")
    public final String LJ;

    @SerializedName("schema_query")
    public final String[] LJFF;

    @SerializedName("common_query")
    public final String[] LJI;

    @SerializedName("get_product_request_black_list")
    public final String[] LJII;

    @SerializedName(MiPushMessage.KEY_ALIAS)
    public final String LJIIIIZZ;

    @SerializedName("method")
    public final String LJIIIZ;

    @SerializedName("filter_request_by_query")
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16OE)) {
            return false;
        }
        C16OE c16oe = (C16OE) obj;
        return Intrinsics.areEqual(this.LIZ, c16oe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16oe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16oe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16oe.LIZLLL) && Intrinsics.areEqual(this.LJ, c16oe.LJ) && Intrinsics.areEqual(this.LJFF, c16oe.LJFF) && Intrinsics.areEqual(this.LJI, c16oe.LJI) && Intrinsics.areEqual(this.LJII, c16oe.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c16oe.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c16oe.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c16oe.LJIIJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String[] strArr = this.LJFF;
        int iHashCode6 = (iHashCode5 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String[] strArr2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (strArr2 == null ? 0 : Arrays.hashCode(strArr2))) * 31;
        String[] strArr3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (strArr3 == null ? 0 : Arrays.hashCode(strArr3))) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJ;
        return iHashCode10 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return "PreRequestProtocol(ignoreGeckoIdCheck=" + this.LIZ + ", bundle=" + this.LIZIZ + ", url=" + this.LIZJ + ", geckoId=" + this.LIZLLL + ", channel=" + this.LJ + ", schemaQuery=" + Arrays.toString(this.LJFF) + ", commonQuery=" + Arrays.toString(this.LJI) + ", getProductRequestBlackList=" + Arrays.toString(this.LJII) + ", alias=" + this.LJIIIIZZ + ", method=" + this.LJIIIZ + ", filterRequestByQuery=" + this.LJIIJ + ')';
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String[] LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJIIJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String[] LJI() {
        return this.LJII;
    }

    public final Boolean LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final String[] LJIIIZ() {
        return this.LJFF;
    }

    public final String LJIIJ() {
        return this.LIZJ;
    }

    public C16OE() {
        this(Boolean.FALSE, "", "", "", "", new String[0], new String[0], new String[0], "", "GET", "");
    }

    public C16OE(Boolean bool, String str, String str2, String str3, String str4, String[] strArr, String[] strArr2, String[] strArr3, String str5, String str6, String str7) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = strArr;
        this.LJI = strArr2;
        this.LJII = strArr3;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = str7;
    }
}
