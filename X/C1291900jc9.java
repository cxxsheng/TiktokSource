package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jc9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291900jc9 {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LIZ;

    @SerializedName("timeout")
    public final List<Long> LIZIZ;

    @SerializedName("forceH11")
    public final Boolean LIZJ;

    @SerializedName("retry_time")
    public final Integer LIZLLL;

    @SerializedName("thd_pri")
    public final Integer LJ;

    @SerializedName("query_param")
    public final List<C404670Fn4> LJFF;

    @SerializedName("retry_param")
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1291900jc9)) {
            return false;
        }
        C1291900jc9 c1291900jc9 = (C1291900jc9) obj;
        return Intrinsics.areEqual(this.LIZ, c1291900jc9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1291900jc9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1291900jc9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1291900jc9.LIZLLL) && Intrinsics.areEqual(this.LJ, c1291900jc9.LJ) && Intrinsics.areEqual(this.LJFF, c1291900jc9.LJFF) && Intrinsics.areEqual(this.LJI, c1291900jc9.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Long> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<C404670Fn4> list2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        return iHashCode6 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RetryPolicy(path=");
        sb.append(this.LIZ);
        sb.append(", timeoutList=");
        sb.append(this.LIZIZ);
        sb.append(", forceH11=");
        sb.append(this.LIZJ);
        sb.append(", retryTime=");
        sb.append(this.LIZLLL);
        sb.append(", threadPriorityLevel=");
        sb.append(this.LJ);
        sb.append(", queryParams=");
        sb.append(this.LJFF);
        sb.append(", retryParam=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final List<C404670Fn4> LIZJ() {
        return this.LJFF;
    }

    public final Boolean LIZLLL() {
        return this.LJI;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public final Integer LJFF() {
        return this.LJ;
    }

    public final List<Long> LJI() {
        return this.LIZIZ;
    }

    public C1291900jc9() {
        this(null, null, Boolean.FALSE, 0, 5, null, Boolean.FALSE);
    }

    public C1291900jc9(String str, List<Long> list, Boolean bool, Integer num, Integer num2, List<C404670Fn4> list2, Boolean bool2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = bool;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = list2;
        this.LJI = bool2;
    }
}
