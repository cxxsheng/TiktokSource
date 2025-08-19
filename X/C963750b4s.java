package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963750b4s {

    @SerializedName("completed_times")
    public final Integer LIZ;

    @SerializedName("has_completed")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963750b4s)) {
            return false;
        }
        C963750b4s c963750b4s = (C963750b4s) obj;
        return Intrinsics.areEqual(this.LIZ, c963750b4s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963750b4s.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishGuideInfo(completedTimes=");
        sb.append(this.LIZ);
        sb.append(", hasCompleted=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C963750b4s() {
        this(null, null);
    }

    public C963750b4s(Integer num, Boolean bool) {
        this.LIZ = num;
        this.LIZIZ = bool;
    }
}
