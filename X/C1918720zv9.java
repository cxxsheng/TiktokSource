package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918720zv9 {

    @SerializedName("ineffective_display_days")
    public final Integer LIZ;

    @SerializedName("display_days_cool_down_hours")
    public final Integer LIZIZ;

    @SerializedName("ineffective_display_times")
    public final Integer LIZJ;

    @SerializedName("display_times_cool_down_hours")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918720zv9)) {
            return false;
        }
        C1918720zv9 c1918720zv9 = (C1918720zv9) obj;
        return Intrinsics.areEqual(this.LIZ, c1918720zv9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918720zv9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1918720zv9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1918720zv9.LIZLLL);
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
        sb.append("GoldIMShareTaskExitRules(ineffectiveDisplayDays=");
        sb.append(this.LIZ);
        sb.append(", displayDaysCoolDownHours=");
        sb.append(this.LIZIZ);
        sb.append(", ineffectiveDisplayTimes=");
        sb.append(this.LIZJ);
        sb.append(", displayTimesCoolDownHours=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public C1918720zv9() {
        this(0, 0, 0, 0);
    }

    public C1918720zv9(Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
    }
}
