package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Oq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C368901Oq {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_message")
    public final String LIZIZ;

    @SerializedName("service_time")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C368901Oq)) {
            return false;
        }
        C368901Oq c368901Oq = (C368901Oq) obj;
        return Intrinsics.areEqual(this.LIZ, c368901Oq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c368901Oq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c368901Oq.LIZJ);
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
        sb.append("DyliteVideoTaskPollingResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMessage=");
        sb.append(this.LIZIZ);
        sb.append(", serviceTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C368901Oq() {
        this(null, null, null);
    }

    public C368901Oq(Integer num, String str, Long l) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = l;
    }
}
