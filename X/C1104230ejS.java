package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ejS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104230ejS {

    @SerializedName("total_time")
    public final Long LIZ;

    @SerializedName("end_timestamp")
    public final Long LIZIZ;

    @SerializedName("toast")
    public String LIZJ;

    @SerializedName("is_finished")
    public Boolean LIZLLL;

    @SerializedName("timer_config")
    public final C1104210ejQ LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104230ejS)) {
            return false;
        }
        C1104230ejS c1104230ejS = (C1104230ejS) obj;
        return Intrinsics.areEqual(this.LIZ, c1104230ejS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104230ejS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104230ejS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1104230ejS.LIZLLL) && Intrinsics.areEqual(this.LJ, c1104230ejS.LJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        C1104210ejQ c1104210ejQ = this.LJ;
        return iHashCode4 + (c1104210ejQ != null ? c1104210ejQ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeInfo(totalTime=");
        sb.append(this.LIZ);
        sb.append(", endTime=");
        sb.append(this.LIZIZ);
        sb.append(", toast=");
        sb.append(this.LIZJ);
        sb.append(", isFinished=");
        sb.append(this.LIZLLL);
        sb.append(", timerConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final C1104210ejQ LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final Long LIZLLL() {
        return this.LIZ;
    }

    public final Boolean LJ() {
        return this.LIZLLL;
    }

    public C1104230ejS() {
        this(null, null, null, null, null);
    }

    public C1104230ejS(Long l, Long l2, String str, Boolean bool, C1104210ejQ c1104210ejQ) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = str;
        this.LIZLLL = bool;
        this.LJ = c1104210ejQ;
    }
}
