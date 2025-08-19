package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HO1, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HO1 {

    @SerializedName("commodityV2")
    public final JsonObject LIZ;

    @SerializedName("head_image_tabs")
    public final JsonArray LIZIZ;

    @SerializedName("images")
    public final JsonArray LIZJ;

    @SerializedName("itemGroupList")
    public final JsonArray LIZLLL;

    @SerializedName("previewPayButton")
    public final C1HO2 LJ;

    @SerializedName("previewOptGroup")
    public final int LJFF;

    @SerializedName("previewPageLogParams")
    public final JsonObject LJI;

    @SerializedName("previewPageSchema")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1HO1)) {
            return false;
        }
        C1HO1 c1ho1 = (C1HO1) obj;
        return Intrinsics.areEqual(this.LIZ, c1ho1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1ho1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1ho1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1ho1.LIZLLL) && Intrinsics.areEqual(this.LJ, c1ho1.LJ) && this.LJFF == c1ho1.LJFF && Intrinsics.areEqual(this.LJI, c1ho1.LJI) && Intrinsics.areEqual(this.LJII, c1ho1.LJII);
    }

    public final int hashCode() {
        JsonObject jsonObject = this.LIZ;
        int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
        JsonArray jsonArray = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jsonArray == null ? 0 : jsonArray.hashCode())) * 31;
        JsonArray jsonArray2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (jsonArray2 == null ? 0 : jsonArray2.hashCode())) * 31;
        JsonArray jsonArray3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (jsonArray3 == null ? 0 : jsonArray3.hashCode())) * 31;
        C1HO2 c1ho2 = this.LJ;
        int iHashCode5 = (((iHashCode4 + (c1ho2 == null ? 0 : c1ho2.hashCode())) * 31) + this.LJFF) * 31;
        JsonObject jsonObject2 = this.LJI;
        int iHashCode6 = (iHashCode5 + (jsonObject2 == null ? 0 : jsonObject2.hashCode())) * 31;
        String str = this.LJII;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewImageDetailPageActionParams(commodityV2=");
        sb.append(this.LIZ);
        sb.append(", headImageTabs=");
        sb.append(this.LIZIZ);
        sb.append(", images=");
        sb.append(this.LIZJ);
        sb.append(", itemGroupList=");
        sb.append(this.LIZLLL);
        sb.append(", previewPayButton=");
        sb.append(this.LJ);
        sb.append(", previewOptGroup=");
        sb.append(this.LJFF);
        sb.append(", previewPageLogParams=");
        sb.append(this.LJI);
        sb.append(", previewPageSchema=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LIZ;
    }

    public final JsonArray LIZIZ() {
        return this.LIZIZ;
    }

    public final JsonArray LIZJ() {
        return this.LIZJ;
    }

    public final JsonArray LIZLLL() {
        return this.LIZLLL;
    }

    public final JsonObject LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LJII;
    }

    public final C1HO2 LJI() {
        return this.LJ;
    }

    public C1HO1() {
        this(null, null, null, null, null, 0, null, null);
    }

    public C1HO1(JsonObject jsonObject, JsonArray jsonArray, JsonArray jsonArray2, JsonArray jsonArray3, C1HO2 c1ho2, int i, JsonObject jsonObject2, String str) {
        this.LIZ = jsonObject;
        this.LIZIZ = jsonArray;
        this.LIZJ = jsonArray2;
        this.LIZLLL = jsonArray3;
        this.LJ = c1ho2;
        this.LJFF = i;
        this.LJI = jsonObject2;
        this.LJII = str;
    }
}
