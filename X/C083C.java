package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083C, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083C {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("mob_interval_hours")
    public final Integer LIZIZ;

    @SerializedName("mob_cold_interval_secs")
    public final Long LIZJ;

    @SerializedName("mob_sample_rate")
    public final Double LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C083C)) {
            return false;
        }
        C083C c083c = (C083C) obj;
        return Intrinsics.areEqual(this.LIZ, c083c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c083c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c083c.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c083c.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Double d = this.LIZLLL;
        return iHashCode3 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SystemSmallEmojiMobConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", mobIntervalHours=");
        sb.append(this.LIZIZ);
        sb.append(", mobColdIntervalSecs=");
        sb.append(this.LIZJ);
        sb.append(", mobSampleRate=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Double LIZLLL() {
        return this.LIZLLL;
    }

    public C083C() {
        this(Boolean.TRUE, 24, 60L, Double.valueOf(0.001d));
    }

    public C083C(Boolean bool, Integer num, Long l, Double d) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = l;
        this.LIZLLL = d;
    }
}
