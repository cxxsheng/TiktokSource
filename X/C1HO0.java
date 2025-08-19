package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HO0, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HO0 {

    @SerializedName("bottomURL")
    public final String LIZ;

    @SerializedName("headerURL")
    public final String LIZIZ;

    @SerializedName("imageItemsTag")
    public final JsonArray LIZJ;

    @SerializedName("imageItemsTagIndex")
    public final JsonArray LIZLLL;

    @SerializedName("images")
    public final List<C01Q0> LJ;

    @SerializedName("items")
    public final JsonArray LJFF;

    @SerializedName("previewPayButton")
    public final C1HO2 LJI;

    @SerializedName("previewPageLogParams")
    public final Map<String, String> LJII;

    @SerializedName("productName")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1HO0)) {
            return false;
        }
        C1HO0 c1ho0 = (C1HO0) obj;
        return Intrinsics.areEqual(this.LIZ, c1ho0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1ho0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1ho0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1ho0.LIZLLL) && Intrinsics.areEqual(this.LJ, c1ho0.LJ) && Intrinsics.areEqual(this.LJFF, c1ho0.LJFF) && Intrinsics.areEqual(this.LJI, c1ho0.LJI) && Intrinsics.areEqual(this.LJII, c1ho0.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1ho0.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JsonArray jsonArray = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (jsonArray == null ? 0 : jsonArray.hashCode())) * 31;
        JsonArray jsonArray2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (jsonArray2 == null ? 0 : jsonArray2.hashCode())) * 31;
        List<C01Q0> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        JsonArray jsonArray3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (jsonArray3 == null ? 0 : jsonArray3.hashCode())) * 31;
        C1HO2 c1ho2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1ho2 == null ? 0 : c1ho2.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        return iHashCode8 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FoodBigImageActionParams(bottomLynxUrl=");
        sb.append(this.LIZ);
        sb.append(", headerLynxUrl=");
        sb.append(this.LIZIZ);
        sb.append(", imageTag=");
        sb.append(this.LIZJ);
        sb.append(", imageTagIndex=");
        sb.append(this.LIZLLL);
        sb.append(", images=");
        sb.append(this.LJ);
        sb.append(", items=");
        sb.append(this.LJFF);
        sb.append(", previewPayButton=");
        sb.append(this.LJI);
        sb.append(", previewPageLogParams=");
        sb.append(this.LJII);
        sb.append(", productName=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final JsonArray LIZJ() {
        return this.LIZJ;
    }

    public final JsonArray LIZLLL() {
        return this.LIZLLL;
    }

    public final List<C01Q0> LJ() {
        return this.LJ;
    }

    public final JsonArray LJFF() {
        return this.LJFF;
    }

    public final C1HO2 LJI() {
        return this.LJI;
    }

    public C1HO0() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C1HO0(String str, String str2, JsonArray jsonArray, JsonArray jsonArray2, List<C01Q0> list, JsonArray jsonArray3, C1HO2 c1ho2, Map<String, String> map, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = jsonArray;
        this.LIZLLL = jsonArray2;
        this.LJ = list;
        this.LJFF = jsonArray3;
        this.LJI = c1ho2;
        this.LJII = map;
        this.LJIIIIZZ = str3;
    }
}
