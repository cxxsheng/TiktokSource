package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317760kHr {

    @SerializedName("midnight_remind_live_time")
    public final Long LIZ;

    @SerializedName("midnight_remind_time_range")
    public final Long LIZIZ;

    @SerializedName("midnight_remind_interval")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1317760kHr)) {
            return false;
        }
        C1317760kHr c1317760kHr = (C1317760kHr) obj;
        return Intrinsics.areEqual(this.LIZ, c1317760kHr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1317760kHr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1317760kHr.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        return iHashCode2 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NightToastAddiction(midnightRemindThreshold=");
        sb.append(this.LIZ);
        sb.append(", midnightRemindTimeRange=");
        sb.append(this.LIZIZ);
        sb.append(", midnightRemindInterval=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public C1317760kHr() {
        this(null, null, null);
    }

    public final boolean LIZLLL() {
        if (this.LIZ != null && this.LIZIZ != null && this.LIZJ != null) {
            return false;
        }
        return true;
    }

    public C1317760kHr(Long l, Long l2, Long l3) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
    }
}
