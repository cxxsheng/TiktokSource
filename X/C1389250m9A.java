package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m9A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389250m9A {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("price")
    public final List<Long> LIZJ;

    @SerializedName("trial_time")
    public final List<Integer> LIZLLL;

    @SerializedName("min_trail_time")
    public final C1389270m9C LJ;

    @SerializedName("max_trail_time")
    public final C1389270m9C LJFF;

    @SerializedName("charge_extra")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389250m9A)) {
            return false;
        }
        C1389250m9A c1389250m9A = (C1389250m9A) obj;
        return Intrinsics.areEqual(this.LIZ, c1389250m9A.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1389250m9A.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1389250m9A.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1389250m9A.LIZLLL) && Intrinsics.areEqual(this.LJ, c1389250m9A.LJ) && Intrinsics.areEqual(this.LJFF, c1389250m9A.LJFF) && Intrinsics.areEqual(this.LJI, c1389250m9A.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<Long> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        C1389270m9C c1389270m9C = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1389270m9C == null ? 0 : c1389270m9C.hashCode())) * 31;
        C1389270m9C c1389270m9C2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1389270m9C2 == null ? 0 : c1389270m9C2.hashCode())) * 31;
        String str2 = this.LJI;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentSettingConfigResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", price=");
        sb.append(this.LIZJ);
        sb.append(", trialTime=");
        sb.append(this.LIZLLL);
        sb.append(", minTrailTimeThreshold=");
        sb.append(this.LJ);
        sb.append(", maxTrailTimeThreshold=");
        sb.append(this.LJFF);
        sb.append(", chargeExtra=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final C1389270m9C LIZIZ() {
        return this.LJFF;
    }

    public final C1389270m9C LIZJ() {
        return this.LJ;
    }

    public final List<Long> LIZLLL() {
        return this.LIZJ;
    }

    public final List<Integer> LJ() {
        return this.LIZLLL;
    }

    public C1389250m9A() {
        this(null, null, null, null, null, null, null);
    }

    public C1389250m9A(Integer num, String str, List<Long> list, List<Integer> list2, C1389270m9C c1389270m9C, C1389270m9C c1389270m9C2, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = c1389270m9C;
        this.LJFF = c1389270m9C2;
        this.LJI = str2;
    }
}
