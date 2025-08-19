package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026600ciF {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("product_id")
    public final String LIZIZ;

    @SerializedName("group_id")
    public final String LIZJ;

    @SerializedName("author_id")
    public final String LIZLLL;

    @SerializedName("ts")
    public final Long LJ;

    @SerializedName("click_product_ctr")
    public final Double LJFF;

    @SerializedName("trigger_list")
    public final List<String> LJI;

    @SerializedName("media_type")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1026600ciF)) {
            return false;
        }
        C1026600ciF c1026600ciF = (C1026600ciF) obj;
        return Intrinsics.areEqual(this.LIZ, c1026600ciF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1026600ciF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1026600ciF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1026600ciF.LIZLLL) && Intrinsics.areEqual(this.LJ, c1026600ciF.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c1026600ciF.LJFF) && Intrinsics.areEqual(this.LJI, c1026600ciF.LJI) && Intrinsics.areEqual(this.LJII, c1026600ciF.LJII);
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
        Double d = this.LJFF;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        List<String> list = this.LJI;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.LJII;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PredictProductInfo(type=");
        sb.append(this.LIZ);
        sb.append(", productId=");
        sb.append(this.LIZIZ);
        sb.append(", groupId=");
        sb.append(this.LIZJ);
        sb.append(", authorId=");
        sb.append(this.LIZLLL);
        sb.append(", ts=");
        sb.append(this.LJ);
        sb.append(", clickProductCtr=");
        sb.append(this.LJFF);
        sb.append(", triggerList=");
        sb.append(this.LJI);
        sb.append(", mediaType=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Double LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final List<String> LJ() {
        return this.LJI;
    }

    public final Long LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public C1026600ciF() {
        this(null, null, null, null, null, null, null, null);
    }

    public C1026600ciF(String str, String str2, String str3, String str4, Long l, Double d, List<String> list, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = l;
        this.LJFF = d;
        this.LJI = list;
        this.LJII = str5;
    }
}
