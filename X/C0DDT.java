package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDT, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DDT {

    @SerializedName("campaign_type")
    public final Integer LIZ;

    @SerializedName("begin_time")
    public final Long LIZIZ;

    @SerializedName("end_time")
    public final Long LIZJ;

    @SerializedName("current_time")
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DDT)) {
            return false;
        }
        C0DDT c0ddt = (C0DDT) obj;
        return Intrinsics.areEqual(this.LIZ, c0ddt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ddt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ddt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ddt.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Campaign(campaignType=");
        sb.append(this.LIZ);
        sb.append(", beginTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append(", currentTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZLLL;
    }

    public final Long LIZLLL() {
        return this.LIZJ;
    }

    public C0DDT() {
        this(null, null, null, null);
    }

    public C0DDT(Integer num, Long l, Long l2, Long l3) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = l3;
    }
}
