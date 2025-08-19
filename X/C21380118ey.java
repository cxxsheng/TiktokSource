package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21380118ey {

    @SerializedName("status")
    public final Integer LIZ;

    @SerializedName("popup")
    public final C21380018ex LIZIZ;

    @SerializedName("hit_frequency_control")
    public final Boolean LIZJ;

    @SerializedName("is_cold")
    public final Boolean LIZLLL;

    @SerializedName("atmosphere_lottie")
    public final C21380218ez LJ;

    @SerializedName("cover_lottie")
    public final C21380318f0 LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21380118ey)) {
            return false;
        }
        C21380118ey c21380118ey = (C21380118ey) obj;
        return Intrinsics.areEqual(this.LIZ, c21380118ey.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21380118ey.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21380118ey.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21380118ey.LIZLLL) && Intrinsics.areEqual(this.LJ, c21380118ey.LJ) && Intrinsics.areEqual(this.LJFF, c21380118ey.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C21380018ex c21380018ex = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c21380018ex == null ? 0 : c21380018ex.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C21380218ez c21380218ez = this.LJ;
        int iHashCode5 = (iHashCode4 + (c21380218ez == null ? 0 : c21380218ez.hashCode())) * 31;
        C21380318f0 c21380318f0 = this.LJFF;
        return iHashCode5 + (c21380318f0 != null ? c21380318f0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketStatusData(status=");
        sb.append(this.LIZ);
        sb.append(", popup=");
        sb.append(this.LIZIZ);
        sb.append(", hitFrequencyControl=");
        sb.append(this.LIZJ);
        sb.append(", isCode=");
        sb.append(this.LIZLLL);
        sb.append(", atmosphereLottie=");
        sb.append(this.LJ);
        sb.append(", coverLottie=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C21380218ez LIZ() {
        return this.LJ;
    }

    public final C21380318f0 LIZIZ() {
        return this.LJFF;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public final C21380018ex LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public final Boolean LJFF() {
        return this.LIZLLL;
    }

    public C21380118ey() {
        this(0, null, Boolean.FALSE, Boolean.FALSE, null, null);
    }

    public C21380118ey(Integer num, C21380018ex c21380018ex, Boolean bool, Boolean bool2, C21380218ez c21380218ez, C21380318f0 c21380318f0) {
        this.LIZ = num;
        this.LIZIZ = c21380018ex;
        this.LIZJ = bool;
        this.LIZLLL = bool2;
        this.LJ = c21380218ez;
        this.LJFF = c21380318f0;
    }
}
