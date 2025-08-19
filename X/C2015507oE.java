package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07oE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2015507oE {

    @SerializedName("once_every_x_days")
    public final Integer LIZ;

    @SerializedName("no_click_period")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2015507oE)) {
            return false;
        }
        C2015507oE c2015507oE = (C2015507oE) obj;
        return Intrinsics.areEqual(this.LIZ, c2015507oE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2015507oE.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddictionToastLimit(onceEveryXDays=");
        sb.append(this.LIZ);
        sb.append(", noClickPeriod=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C2015507oE() {
        this(1, 1);
    }

    public C2015507oE(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
