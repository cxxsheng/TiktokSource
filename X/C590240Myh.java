package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Myh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C590240Myh {

    @SerializedName("adjust_fling")
    public final Integer LIZ;

    @SerializedName("boost_fling_max_threshold")
    public final Integer LIZIZ;

    @SerializedName("limit_max_fling_threshold")
    public final Integer LIZJ;

    @SerializedName("lim_max_fling")
    public final Integer LIZLLL;

    @SerializedName("boost_fling_percent")
    public final Float LJ;

    @SerializedName("limit_fling_percent")
    public final Float LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C590240Myh)) {
            return false;
        }
        C590240Myh c590240Myh = (C590240Myh) obj;
        return Intrinsics.areEqual(this.LIZ, c590240Myh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c590240Myh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c590240Myh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c590240Myh.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c590240Myh.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c590240Myh.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Float f = this.LJ;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LJFF;
        return iHashCode5 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallFlingParams(adjustFling=");
        sb.append(this.LIZ);
        sb.append(", boostFlingMaxThreshold=");
        sb.append(this.LIZIZ);
        sb.append(", limitMaxFlingThreshold=");
        sb.append(this.LIZJ);
        sb.append(", limitMaxFling=");
        sb.append(this.LIZLLL);
        sb.append(", boostFlingPercent=");
        sb.append(this.LJ);
        sb.append(", limitFlingPercent=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Float LIZJ() {
        return this.LJ;
    }

    public final Float LIZLLL() {
        return this.LJFF;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public C590240Myh() {
        this(0, null, null, null, null, null);
    }

    public C590240Myh(Integer num, Integer num2, Integer num3, Integer num4, Float f, Float f2) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = f;
        this.LJFF = f2;
    }
}
