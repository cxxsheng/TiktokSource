package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LUS, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LUS {

    @SerializedName("content_cache_key")
    public String LIZ;

    @SerializedName("segment_get_timestamp_ms")
    public Long LIZIZ;

    @SerializedName("segment_send_timestamp_ms")
    public Long LIZJ;

    @SerializedName("segment_set_timestamp_ms")
    public Long LIZLLL;

    @SerializedName("segment_start2send_cost")
    public Integer LJ;

    @SerializedName("segment_start_timestamp_ms")
    public Long LJFF;

    @SerializedName("engine_is_deep_model")
    public Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LUS)) {
            return false;
        }
        C0LUS c0lus = (C0LUS) obj;
        return Intrinsics.areEqual(this.LIZ, c0lus.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0lus.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0lus.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0lus.LIZLLL) && Intrinsics.areEqual(this.LJ, c0lus.LJ) && Intrinsics.areEqual(this.LJFF, c0lus.LJFF) && Intrinsics.areEqual(this.LJI, c0lus.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Long l4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Integer num2 = this.LJI;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TraceInfo(contentCacheKey=");
        sb.append(this.LIZ);
        sb.append(", segmentGetTimestampMs=");
        sb.append(this.LIZIZ);
        sb.append(", segmentSendTimestampMs=");
        sb.append(this.LIZJ);
        sb.append(", segmentSetTimestampMs=");
        sb.append(this.LIZLLL);
        sb.append(", segmentStart2sendCost=");
        sb.append(this.LJ);
        sb.append(", segmentStartTimestampMs=");
        sb.append(this.LJFF);
        sb.append(", engineIsDeepModel=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJI;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public final Long LIZJ() {
        return this.LIZLLL;
    }

    public final Long LIZLLL() {
        return this.LJFF;
    }

    public C0LUS() {
        this(null, null, null, null, null, null, null);
    }

    public C0LUS(String str, Long l, Long l2, Long l3, Integer num, Long l4, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = l3;
        this.LJ = num;
        this.LJFF = l4;
        this.LJI = num2;
    }
}
