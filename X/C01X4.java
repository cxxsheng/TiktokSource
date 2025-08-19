package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01X4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01X4 {

    @SerializedName("card_type")
    public final Integer LIZ;

    @SerializedName("poi_name")
    public final String LIZIZ;

    @SerializedName("tags")
    public final List<String> LIZJ;

    @SerializedName("poi_head_image")
    public final C370101Pc LIZLLL;

    @SerializedName("product")
    public final C01X3 LJ;

    @SerializedName("distance")
    public final String LJFF;

    @SerializedName("laxin_banner_raw_data")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01X4)) {
            return false;
        }
        C01X4 c01x4 = (C01X4) obj;
        return Intrinsics.areEqual(this.LIZ, c01x4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01x4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01x4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01x4.LIZLLL) && Intrinsics.areEqual(this.LJ, c01x4.LJ) && Intrinsics.areEqual(this.LJFF, c01x4.LJFF) && Intrinsics.areEqual(this.LJI, c01x4.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        C370101Pc c370101Pc = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c370101Pc == null ? 0 : c370101Pc.hashCode())) * 31;
        C01X3 c01x3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c01x3 == null ? 0 : c01x3.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAnchorCardInfo(cardType=");
        sb.append(this.LIZ);
        sb.append(", poiName=");
        sb.append(this.LIZIZ);
        sb.append(", tags=");
        sb.append(this.LIZJ);
        sb.append(", poiHeadImage=");
        sb.append(this.LIZLLL);
        sb.append(", product=");
        sb.append(this.LJ);
        sb.append(", distance=");
        sb.append(this.LJFF);
        sb.append(", laxinRawData=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01X4() {
        this(0, null, null, null, null, null, null);
    }

    public C01X4(Integer num, String str, List<String> list, C370101Pc c370101Pc, C01X3 c01x3, String str2, String str3) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = c370101Pc;
        this.LJ = c01x3;
        this.LJFF = str2;
        this.LJI = str3;
    }
}
