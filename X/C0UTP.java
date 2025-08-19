package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTP {

    @SerializedName("retry_interval")
    public final Long LIZ;

    @SerializedName("retry_max_times")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTP)) {
            return false;
        }
        C0UTP c0utp = (C0UTP) obj;
        return Intrinsics.areEqual(this.LIZ, c0utp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0utp.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestConfig(retryInterval=");
        sb.append(this.LIZ);
        sb.append(", retryMaxTimes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public C0UTP(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
