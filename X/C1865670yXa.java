package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865670yXa {

    @SerializedName("status")
    public final Integer LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("sub_title")
    public final String LIZJ;

    @SerializedName("data_page_schema")
    public final String LIZLLL;

    @SerializedName("benefits_page_schema")
    public final String LJ;

    @SerializedName("optimization_page_schema")
    public final String LJFF;

    @SerializedName("item_list")
    public final List<C557810LnU> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1865670yXa)) {
            return false;
        }
        C1865670yXa c1865670yXa = (C1865670yXa) obj;
        return Intrinsics.areEqual(this.LIZ, c1865670yXa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1865670yXa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1865670yXa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1865670yXa.LIZLLL) && Intrinsics.areEqual(this.LJ, c1865670yXa.LJ) && Intrinsics.areEqual(this.LJFF, c1865670yXa.LJFF) && Intrinsics.areEqual(this.LJI, c1865670yXa.LJI);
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
        List<C557810LnU> list = this.LJI;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighMerchantStatistic(status=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZJ);
        sb.append(", pageSchema=");
        sb.append(this.LIZLLL);
        sb.append(", benefitsSchema=");
        sb.append(this.LJ);
        sb.append(", optimizationSchema=");
        sb.append(this.LJFF);
        sb.append(", items=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final List<C557810LnU> LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public C1865670yXa() {
        this(null, null, null, null, null, null, null);
    }

    public C1865670yXa(Integer num, String str, String str2, String str3, String str4, String str5, List<C557810LnU> list) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = list;
    }
}
