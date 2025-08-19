package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136700fZp {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("delay_duration")
    public final Long LIZIZ;

    @SerializedName("guide_info")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1136700fZp)) {
            return false;
        }
        C1136700fZp c1136700fZp = (C1136700fZp) obj;
        return Intrinsics.areEqual(this.LIZ, c1136700fZp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1136700fZp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1136700fZp.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedCardInsert(enable=");
        sb.append(this.LIZ);
        sb.append(", delayDuration=");
        sb.append(this.LIZIZ);
        sb.append(", guideInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C1136700fZp() {
        this(Boolean.FALSE, -1L, null);
    }

    public C1136700fZp(Boolean bool, Long l, String str) {
        this.LIZ = bool;
        this.LIZIZ = l;
        this.LIZJ = str;
    }
}
