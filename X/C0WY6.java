package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WY6, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WY6 {

    @SerializedName("entry_id")
    public final String LIZ;

    @SerializedName("main_title")
    public final String LIZIZ;

    @SerializedName("sub_title")
    public String LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    @SerializedName("detail_type")
    public final int LJ;

    @SerializedName("detail_info")
    public String LJFF;

    @SerializedName("detail_icon")
    public final C0WY2 LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WY6)) {
            return false;
        }
        C0WY6 c0wy6 = (C0WY6) obj;
        return Intrinsics.areEqual(this.LIZ, c0wy6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0wy6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0wy6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0wy6.LIZLLL) && this.LJ == c0wy6.LJ && Intrinsics.areEqual(this.LJFF, c0wy6.LJFF) && Intrinsics.areEqual(this.LJI, c0wy6.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJ) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        C0WY2 c0wy2 = this.LJI;
        return iHashCode5 + (c0wy2 != null ? c0wy2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AssetEntry(entryId=");
        sb.append(this.LIZ);
        sb.append(", mainTitle=");
        sb.append(this.LIZIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", detailType=");
        sb.append(this.LJ);
        sb.append(", detailInfo=");
        sb.append(this.LJFF);
        sb.append(", detailIcon=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0WY2 LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final void LJIIIIZZ() {
        this.LJFF = "****";
    }

    public C0WY6() {
        this("", "", "", "", 0, "", null);
    }

    public final void LJIIIZ(String str) {
        this.LIZJ = str;
    }

    public static C0WY6 LIZ(C0WY6 c0wy6) {
        String str = c0wy6.LIZ;
        String str2 = c0wy6.LIZIZ;
        String str3 = c0wy6.LIZJ;
        String str4 = c0wy6.LIZLLL;
        int i = c0wy6.LJ;
        String str5 = c0wy6.LJFF;
        C0WY2 c0wy2 = c0wy6.LJI;
        c0wy6.getClass();
        return new C0WY6(str, str2, str3, str4, i, str5, c0wy2);
    }

    public C0WY6(String str, String str2, String str3, String str4, int i, String str5, C0WY2 c0wy2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = str5;
        this.LJI = c0wy2;
    }
}
