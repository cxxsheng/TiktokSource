package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01YG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YG {

    @SerializedName("status_code")
    public Integer LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("next_interval")
    public Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01YG)) {
            return false;
        }
        C01YG c01yg = (C01YG) obj;
        return Intrinsics.areEqual(this.LIZ, c01yg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01yg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01yg.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyBubblePollingResponseStruct(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMessage=");
        sb.append(this.LIZIZ);
        sb.append(", nextInterval=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public C01YG() {
        this(null, null, null);
    }

    public C01YG(Integer num, String str, Long l) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = l;
    }
}
