package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.property.AlbumSearchConfig;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QUJ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QUJ {

    @SerializedName("enabled")
    public final boolean LIZ;

    @SerializedName("search_placeholder")
    public final String LIZIZ;

    @SerializedName("cluster_order")
    public final String[] LIZJ;

    @SerializedName("permission_default")
    public final boolean LIZLLL;

    @SerializedName("enable_non_main_shoot_way")
    public final boolean LJ;

    @SerializedName("cluster_min_size")
    public final int LJFF;

    @SerializedName("cluster_max_size")
    public final int LJI;

    @SerializedName("enable_scan_coverage")
    public final double LJII;

    @SerializedName("filter_asset_size")
    public final int LJIIIIZZ;

    @SerializedName("enable_scan_count")
    public final int LJIIIZ;

    public C0QUJ() {
        this(false, null, null, false, false, 0, 0, 0.0d, 0, 0, 1023, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0QUJ)) {
            return false;
        }
        C0QUJ c0quj = (C0QUJ) obj;
        return this.LIZ == c0quj.LIZ && Intrinsics.areEqual(this.LIZIZ, c0quj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0quj.LIZJ) && this.LIZLLL == c0quj.LIZLLL && this.LJ == c0quj.LJ && this.LJFF == c0quj.LJFF && this.LJI == c0quj.LJI && Double.compare(this.LJII, c0quj.LJII) == 0 && this.LJIIIIZZ == c0quj.LJIIIIZZ && this.LJIIIZ == c0quj.LJIIIZ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String[] strArr = this.LIZJ;
        int iHashCode2 = (((((((((iHashCode + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LJII);
        return ((((iHashCode2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", searchPlaceHolder=");
        sb.append(this.LIZIZ);
        sb.append(", order=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", permissionDefault=");
        sb.append(this.LIZLLL);
        sb.append(", enableNonMainShootWay=");
        sb.append(this.LJ);
        sb.append(", clusterMinSize=");
        sb.append(this.LJFF);
        sb.append(", clusterMaxSize=");
        sb.append(this.LJI);
        sb.append(", enableScanCoverage=");
        sb.append(this.LJII);
        sb.append(", filterAssetSize=");
        sb.append(this.LJIIIIZZ);
        sb.append(", enableScanCount=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LJIIIZ;
    }

    public final double LJFF() {
        return this.LJII;
    }

    public final int LJI() {
        return this.LJIIIIZZ;
    }

    public final String[] LJII() {
        return this.LIZJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final String LJIIIZ() {
        return this.LIZIZ;
    }

    public C0QUJ(boolean z, String str, String[] strArr, boolean z2, boolean z3, int i, int i2, double d, int i3, int i4) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = strArr;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = d;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = i4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0QUJ(boolean z, String str, String[] strArr, boolean z2, boolean z3, int i, int i2, double d, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        int i6 = i4;
        int i7 = i3;
        double d2 = d;
        int i8 = i2;
        boolean z4 = z3;
        boolean z5 = z2;
        String[] strArr2 = strArr;
        String str2 = str;
        boolean z6 = (i5 & 1) != 0 ? false : z;
        str2 = (i5 & 2) != 0 ? "搜索美食、自拍、风景" : str2;
        if ((i5 & 4) != 0) {
            C0QUJ c0quj = AlbumSearchConfig.LIZ;
            strArr2 = AlbumSearchConfig.LIZJ;
        }
        this(z6, str2, strArr2, (i5 & 8) != 0 ? true : z5, (i5 & 16) != 0 ? true : z4, (i5 & 32) == 0 ? i : 1, (i5 & 64) != 0 ? 10 : i8, (i5 & 128) != 0 ? 0.9d : d2, (i5 & 256) != 0 ? 5 : i7, (i5 & 512) != 0 ? -1 : i6);
    }
}
