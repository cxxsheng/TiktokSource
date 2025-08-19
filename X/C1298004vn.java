package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04vn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1298004vn {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("valid_hours")
    public int LIZIZ;

    @SerializedName("max_times")
    public int LIZJ;

    @SerializedName("panel_title")
    public String LIZLLL;

    @SerializedName("panel_subtitle")
    public String LJ;

    @SerializedName("negative_title")
    public String LJFF;

    @SerializedName("positive_title")
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1298004vn)) {
            return false;
        }
        C1298004vn c1298004vn = (C1298004vn) obj;
        return this.LIZ == c1298004vn.LIZ && this.LIZIZ == c1298004vn.LIZIZ && this.LIZJ == c1298004vn.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1298004vn.LIZLLL) && Intrinsics.areEqual(this.LJ, c1298004vn.LJ) && Intrinsics.areEqual(this.LJFF, c1298004vn.LJFF) && Intrinsics.areEqual(this.LJI, c1298004vn.LJI);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", validHours=");
        sb.append(this.LIZIZ);
        sb.append(", maxTimes=");
        sb.append(this.LIZJ);
        sb.append(", panelTitle=");
        sb.append(this.LIZLLL);
        sb.append(", panelSubtitle=");
        sb.append(this.LJ);
        sb.append(", negativeTitle=");
        sb.append(this.LJFF);
        sb.append(", positiveTitle=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public C1298004vn() {
        this(false, 48, 3, "开启个性化推荐功能", "个性为你推荐更多感兴趣的内容", "稍后再说", "一键开启");
    }

    public C1298004vn(boolean z, int i, int i2, String str, String str2, String str3, String str4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
    }
}
