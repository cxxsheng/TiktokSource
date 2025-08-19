package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vRn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746760vRn {

    @SerializedName("init_speed")
    public final Long LIZ;

    @SerializedName("min_speed")
    public final Long LIZIZ;

    @SerializedName("max_speed")
    public final Long LIZJ;

    @SerializedName("stutter_threshold")
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1746760vRn)) {
            return false;
        }
        C1746760vRn c1746760vRn = (C1746760vRn) obj;
        return Intrinsics.areEqual(this.LIZ, c1746760vRn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1746760vRn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1746760vRn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1746760vRn.LIZLLL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LIZLLL;
        return iHashCode3 + (l4 != null ? l4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamMsgSpeedConfig(initSpeed=");
        sb.append(this.LIZ);
        sb.append(", minSpeed=");
        sb.append(this.LIZIZ);
        sb.append(", maxSpeed=");
        sb.append(this.LIZJ);
        sb.append(", stutterThreshold=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public final Long LIZLLL() {
        return this.LIZLLL;
    }

    public C1746760vRn() {
        this(100L, 30L, 120L, 500L);
    }

    public C1746760vRn(Long l, Long l2, Long l3, Long l4) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = l4;
    }
}
