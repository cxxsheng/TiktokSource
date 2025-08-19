package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HO2, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HO2 {

    @SerializedName("buttonInfo")
    public final JsonObject LIZ;

    @SerializedName("productName")
    public final String LIZIZ;

    @SerializedName("currentPriceStr")
    public final String LIZJ;

    @SerializedName("discountText")
    public final String LIZLLL;

    @SerializedName("originPriceStr")
    public final String LJ;

    @SerializedName("paySubText")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1HO2)) {
            return false;
        }
        C1HO2 c1ho2 = (C1HO2) obj;
        return Intrinsics.areEqual(this.LIZ, c1ho2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1ho2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1ho2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1ho2.LIZLLL) && Intrinsics.areEqual(this.LJ, c1ho2.LJ) && Intrinsics.areEqual(this.LJFF, c1ho2.LJFF);
    }

    public final int hashCode() {
        JsonObject jsonObject = this.LIZ;
        int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewPayButtonData(buttonInfo=");
        sb.append(this.LIZ);
        sb.append(", productName=");
        sb.append(this.LIZIZ);
        sb.append(", currentPriceStr=");
        sb.append(this.LIZJ);
        sb.append(", discountText=");
        sb.append(this.LIZLLL);
        sb.append(", originPriceStr=");
        sb.append(this.LJ);
        sb.append(", paySubText=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C1HO2() {
        this(null, null, null, null, null, null);
    }

    public C1HO2(JsonObject jsonObject, String str, String str2, String str3, String str4, String str5) {
        this.LIZ = jsonObject;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
    }
}
