package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08n0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2262708n0 {

    @SerializedName("has_more")
    public final boolean LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    @SerializedName("preload_target_node_tag")
    public final String LIZJ;

    @SerializedName("trigger_preload_remain_count")
    public final int LIZLLL;

    @SerializedName("poi_loading_mode")
    public final int LJ;

    @SerializedName("background_color")
    public final String LJFF;

    @SerializedName("poi_skin_mode")
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2262708n0)) {
            return false;
        }
        C2262708n0 c2262708n0 = (C2262708n0) obj;
        return this.LIZ == c2262708n0.LIZ && Intrinsics.areEqual(this.LIZIZ, c2262708n0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2262708n0.LIZJ) && this.LIZLLL == c2262708n0.LIZLLL && this.LJ == c2262708n0.LJ && Intrinsics.areEqual(this.LJFF, c2262708n0.LJFF) && this.LJI == c2262708n0.LJI;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str3 = this.LJFF;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoLoadMoreData(hasMore=");
        sb.append(this.LIZ);
        sb.append(", desc=");
        sb.append(this.LIZIZ);
        sb.append(", preLoadTag=");
        sb.append(this.LIZJ);
        sb.append(", preLoadCount=");
        sb.append(this.LIZLLL);
        sb.append(", poiLoadingMode=");
        sb.append(this.LJ);
        sb.append(", backgroundColor=");
        sb.append(this.LJFF);
        sb.append(", poiSkinMode=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public C2262708n0() {
        this(true, null, null, 0, 0, null, 0);
    }

    public C2262708n0(boolean z, String str, String str2, int i, int i2, String str3, int i3) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = str3;
        this.LJI = i3;
    }
}
