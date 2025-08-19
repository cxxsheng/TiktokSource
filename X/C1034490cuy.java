package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cuy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034490cuy {

    @SerializedName("btn_type")
    public Integer LIZ;

    @SerializedName("text")
    public String LIZIZ;

    @SerializedName("icon")
    public String LIZJ;

    @SerializedName("bg_color")
    public String LIZLLL;

    @SerializedName("text_color")
    public String LJ;

    @SerializedName("schema")
    public String LJFF;

    @SerializedName("color_change")
    public C2050007tn LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1034490cuy)) {
            return false;
        }
        C1034490cuy c1034490cuy = (C1034490cuy) obj;
        return Intrinsics.areEqual(this.LIZ, c1034490cuy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1034490cuy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1034490cuy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1034490cuy.LIZLLL) && Intrinsics.areEqual(this.LJ, c1034490cuy.LJ) && Intrinsics.areEqual(this.LJFF, c1034490cuy.LJFF) && Intrinsics.areEqual(this.LJI, c1034490cuy.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        C2050007tn c2050007tn = this.LJI;
        return iHashCode6 + (c2050007tn != null ? c2050007tn.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final C2050007tn LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LJ;
    }

    public C1034490cuy() {
        this(-1, "", null, null, null, "", null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btn_type = ");
        sb.append(this.LIZ);
        sb.append(", text = ");
        sb.append(this.LIZIZ);
        sb.append(", schema = ");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public C1034490cuy(Integer num, String str, String str2, String str3, String str4, String str5, C2050007tn c2050007tn) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = c2050007tn;
    }
}
