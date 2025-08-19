package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07kq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1994507kq {

    @SerializedName("time_limit_sec")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1994507kq) && Intrinsics.areEqual(this.LIZ, ((C1994507kq) obj).LIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PeriodLimit(timeLimitSec=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C1994507kq() {
        this(null);
    }

    public C1994507kq(Integer num) {
        this.LIZ = num;
    }
}
