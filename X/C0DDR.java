package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDR, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DDR {

    @SerializedName("prefix")
    public final String LIZ;

    @SerializedName("suffix")
    public final String LIZIZ;

    @SerializedName("min_price")
    public final Long LIZJ;

    @SerializedName("max_price")
    public final Long LIZLLL;

    @SerializedName("regular_price")
    public final Long LJ;

    @SerializedName("discount_price")
    public final C0DDS LJFF;

    @SerializedName("text_ui")
    public final C338980DAn LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DDR)) {
            return false;
        }
        C0DDR c0ddr = (C0DDR) obj;
        return Intrinsics.areEqual(this.LIZ, c0ddr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ddr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ddr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ddr.LIZLLL) && Intrinsics.areEqual(this.LJ, c0ddr.LJ) && Intrinsics.areEqual(this.LJFF, c0ddr.LJFF) && Intrinsics.areEqual(this.LJI, c0ddr.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        C0DDS c0dds = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c0dds == null ? 0 : c0dds.hashCode())) * 31;
        C338980DAn c338980DAn = this.LJI;
        return iHashCode6 + (c338980DAn != null ? c338980DAn.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductPrice(prefix=");
        sb.append(this.LIZ);
        sb.append(", suffix=");
        sb.append(this.LIZIZ);
        sb.append(", minPrice=");
        sb.append(this.LIZJ);
        sb.append(", maxPrice=");
        sb.append(this.LIZLLL);
        sb.append(", regularPrice=");
        sb.append(this.LJ);
        sb.append(", discountPrice=");
        sb.append(this.LJFF);
        sb.append(", textUI=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0DDS LIZ() {
        return this.LJFF;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Long LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final C338980DAn LJFF() {
        return this.LJI;
    }

    public C0DDR() {
        this(null, null, null, null, null, null, null);
    }

    public C0DDR(String str, String str2, Long l, Long l2, Long l3, C0DDS c0dds, C338980DAn c338980DAn) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = l3;
        this.LJFF = c0dds;
        this.LJI = c338980DAn;
    }
}
