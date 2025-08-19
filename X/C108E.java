package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.108E, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C108E {

    @SerializedName("button_style")
    public final Integer LIZ;

    @SerializedName("show_day_num")
    public final Integer LIZIZ;

    @SerializedName("disappear_day_num")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C108E)) {
            return false;
        }
        C108E c108e = (C108E) obj;
        return Intrinsics.areEqual(this.LIZ, c108e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c108e.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c108e.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadSideBarLoginConfig(btnStyle=");
        sb.append(this.LIZ);
        sb.append(", showDayNum=");
        sb.append(this.LIZIZ);
        sb.append(", disappearDayNum=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public C108E() {
        this(null, null, null);
    }

    public C108E(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
