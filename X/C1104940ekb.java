package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104940ekb {

    @SerializedName("page_view")
    public final C1104970eke LIZ;

    @SerializedName("start_time")
    public final Long LIZIZ;

    @SerializedName("end_time")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104940ekb)) {
            return false;
        }
        C1104940ekb c1104940ekb = (C1104940ekb) obj;
        return Intrinsics.areEqual(this.LIZ, c1104940ekb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104940ekb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104940ekb.LIZJ);
    }

    public final int hashCode() {
        C1104970eke c1104970eke = this.LIZ;
        int iHashCode = (c1104970eke == null ? 0 : c1104970eke.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoTask(pageView=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final C1104970eke LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public C1104940ekb() {
        this(null, 0L, 0L);
    }

    public C1104940ekb(C1104970eke c1104970eke, Long l, Long l2) {
        this.LIZ = c1104970eke;
        this.LIZIZ = l;
        this.LIZJ = l2;
    }
}
