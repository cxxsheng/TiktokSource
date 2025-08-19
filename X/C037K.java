package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037K, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037K {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("timestamp_min")
    public Long LIZIZ;

    @SerializedName("timestamp_max")
    public Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C037K)) {
            return false;
        }
        C037K c037k = (C037K) obj;
        return Intrinsics.areEqual(this.LIZ, c037k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c037k.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c037k.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiTabHeaderConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", timestampMin=");
        sb.append(this.LIZIZ);
        sb.append(", timestampMax=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public C037K() {
        this(null, null, null);
    }

    public C037K(Integer num, Long l, Long l2) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = l2;
    }
}
