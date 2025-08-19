package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zv3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918660zv3 {

    @SerializedName("bottom_timeout")
    public final Integer LIZ;

    @SerializedName("bottom_timeout_gray")
    public final Integer LIZIZ;

    @SerializedName("bottom_freq_limit_duration")
    public final Integer LIZJ;

    @SerializedName("bottom_freq_limit_count")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918660zv3)) {
            return false;
        }
        C1918660zv3 c1918660zv3 = (C1918660zv3) obj;
        return Intrinsics.areEqual(this.LIZ, c1918660zv3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918660zv3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1918660zv3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1918660zv3.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomTimeoutGrayConfig(bottomTimeout=");
        sb.append(this.LIZ);
        sb.append(", bottomTimeOutGray=");
        sb.append(this.LIZIZ);
        sb.append(", bottomLimitDuration=");
        sb.append(this.LIZJ);
        sb.append(", bottomLimitCount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public C1918660zv3() {
        this(null, null, null, null);
    }

    public C1918660zv3(Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
    }
}
