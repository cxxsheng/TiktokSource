package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u72, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695450u72 {

    @SerializedName("send_uniq_id")
    public String LIZ;

    @SerializedName("spu_id")
    public String LIZIZ;

    @SerializedName("sku_id")
    public String LIZJ;

    @SerializedName("content_id")
    public String LIZLLL;

    @SerializedName("timestamp")
    public Long LJ;

    @SerializedName("sign")
    public String LJFF;

    @SerializedName("episode_rank")
    public Long LJI;

    @SerializedName("biz_type")
    public Integer LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1695450u72)) {
            return false;
        }
        C1695450u72 c1695450u72 = (C1695450u72) obj;
        return Intrinsics.areEqual(this.LIZ, c1695450u72.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1695450u72.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1695450u72.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1695450u72.LIZLLL) && Intrinsics.areEqual(this.LJ, c1695450u72.LJ) && Intrinsics.areEqual(this.LJFF, c1695450u72.LJFF) && Intrinsics.areEqual(this.LJI, c1695450u72.LJI) && Intrinsics.areEqual(this.LJII, c1695450u72.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LJII;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendAwardBaseConfig(uniqId=");
        sb.append(this.LIZ);
        sb.append(", spuID=");
        sb.append(this.LIZIZ);
        sb.append(", skuID=");
        sb.append(this.LIZJ);
        sb.append(", contentID=");
        sb.append(this.LIZLLL);
        sb.append(", timestamp=");
        sb.append(this.LJ);
        sb.append(", certificate=");
        sb.append(this.LJFF);
        sb.append(", episode=");
        sb.append(this.LJI);
        sb.append(", biz=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1695450u72() {
        this("", null, null, null, null, null, null, null);
    }

    public C1695450u72(String str, String str2, String str3, String str4, Long l, String str5, Long l2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = l;
        this.LJFF = str5;
        this.LJI = l2;
        this.LJII = num;
    }
}
