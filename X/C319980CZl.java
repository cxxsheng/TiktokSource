package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319980CZl {

    @SerializedName("count_in_live_time")
    public final Integer LIZ;

    @SerializedName("count_in_multi_image")
    public final Integer LIZIZ;

    @SerializedName("need_count_live_inner_rule")
    public final Function0<Boolean> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319980CZl)) {
            return false;
        }
        C319980CZl c319980CZl = (C319980CZl) obj;
        return Intrinsics.areEqual(this.LIZ, c319980CZl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319980CZl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319980CZl.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Function0<Boolean> function0 = this.LIZJ;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantTaskData(countLiveTime=");
        sb.append(this.LIZ);
        sb.append(", countImageTime=");
        sb.append(this.LIZIZ);
        sb.append(", needCountLiveInnerRule=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Function0<Boolean> LIZJ() {
        return this.LIZJ;
    }

    public C319980CZl() {
        this(0, 0, null);
    }

    public C319980CZl(Integer num, Integer num2, Function0<Boolean> function0) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = function0;
    }
}
