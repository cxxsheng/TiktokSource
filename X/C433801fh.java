package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C433801fh {

    @SerializedName("completed_count")
    public final Integer LIZ;

    @SerializedName("daily_upperbound")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C433801fh)) {
            return false;
        }
        C433801fh c433801fh = (C433801fh) obj;
        return Intrinsics.areEqual(this.LIZ, c433801fh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c433801fh.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskProgress(completedCount=");
        sb.append(this.LIZ);
        sb.append(", dailyUpperbound=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C433801fh() {
        this(0, 0);
    }

    public C433801fh(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
