package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03rh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1017803rh {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("sample_count")
    public final Integer LIZIZ;

    @SerializedName("contrast_value")
    public final Float LIZJ;

    @SerializedName("interval")
    public final Integer LIZLLL;

    @SerializedName("sample_times")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1017803rh)) {
            return false;
        }
        C1017803rh c1017803rh = (C1017803rh) obj;
        return this.LIZ == c1017803rh.LIZ && Intrinsics.areEqual(this.LIZIZ, c1017803rh.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1017803rh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1017803rh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1017803rh.LJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.LIZJ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJ;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BadgeMonitorConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", sampleCount=");
        sb.append(this.LIZIZ);
        sb.append(", contrastValue=");
        sb.append(this.LIZJ);
        sb.append(", interval=");
        sb.append(this.LIZLLL);
        sb.append(", sampleTimes=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public C1017803rh() {
        this(false, null, null, null, null);
    }

    public C1017803rh(boolean z, Integer num, Float f, Integer num2, Integer num3) {
        this.LIZ = z;
        this.LIZIZ = num;
        this.LIZJ = f;
        this.LIZLLL = num2;
        this.LJ = num3;
    }
}
