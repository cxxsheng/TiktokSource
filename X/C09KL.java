package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09KL, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09KL {

    @SerializedName("highlight_episode_id")
    public final String LIZ;

    @SerializedName("start_time_in_millisecond")
    public final Integer LIZIZ;

    @SerializedName("end_time_in_millisecond")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C09KL)) {
            return false;
        }
        C09KL c09kl = (C09KL) obj;
        return Intrinsics.areEqual(this.LIZ, c09kl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c09kl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c09kl.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighlightStruct(highlightEpisodeId=");
        sb.append(this.LIZ);
        sb.append(", startTimeInMillisecond=");
        sb.append(this.LIZIZ);
        sb.append(", endTimeInMillisecond=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C09KL() {
        this(null, null, null);
    }

    public C09KL(String str, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
    }
}
