package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968590bCg {

    @SerializedName("origin_source")
    public final String LIZ;

    @SerializedName("delay_reason")
    public final int LIZIZ;

    @SerializedName("showed_bubbles")
    public final List<String> LIZJ;
    public final transient long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968590bCg)) {
            return false;
        }
        C968590bCg c968590bCg = (C968590bCg) obj;
        return Intrinsics.areEqual(this.LIZ, c968590bCg.LIZ) && this.LIZIZ == c968590bCg.LIZIZ && Intrinsics.areEqual(this.LIZJ, c968590bCg.LIZJ) && this.LIZLLL == c968590bCg.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        long j = this.LIZLLL;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DelayRequestBubbleMsg(originSource=");
        sb.append(this.LIZ);
        sb.append(", delayRequestReason=");
        sb.append(this.LIZIZ);
        sb.append(", showedBubbles=");
        sb.append(this.LIZJ);
        sb.append(", taskJoinQueueTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public C968590bCg() {
        this(null, 0, null, -1L);
    }

    public C968590bCg(String str, int i, List<String> list, long j) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = list;
        this.LIZLLL = j;
    }
}
