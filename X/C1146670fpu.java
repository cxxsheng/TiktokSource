package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fpu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146670fpu {

    @SerializedName("delay_duration")
    public final Long LIZ;

    @SerializedName("index")
    public final Integer LIZIZ;

    @SerializedName("has_more")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1146670fpu)) {
            return false;
        }
        C1146670fpu c1146670fpu = (C1146670fpu) obj;
        return Intrinsics.areEqual(this.LIZ, c1146670fpu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1146670fpu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1146670fpu.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InsertInfo(delayDuration=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public C1146670fpu() {
        this(-1L, 4, Boolean.TRUE);
    }

    public C1146670fpu(Long l, Integer num, Boolean bool) {
        this.LIZ = l;
        this.LIZIZ = num;
        this.LIZJ = bool;
    }
}
