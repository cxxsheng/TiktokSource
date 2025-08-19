package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FuX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409300FuX {

    @SerializedName("interval")
    public final long LIZ;

    @SerializedName("guide")
    public final Map<Integer, Integer> LIZIZ;

    @SerializedName("vibrate_time")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409300FuX)) {
            return false;
        }
        C409300FuX c409300FuX = (C409300FuX) obj;
        return this.LIZ == c409300FuX.LIZ && Intrinsics.areEqual(this.LIZIZ, c409300FuX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c409300FuX.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Map<Integer, Integer> map = this.LIZIZ;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggAnimatorConfig(interval=");
        sb.append(this.LIZ);
        sb.append(", guide=");
        sb.append(this.LIZIZ);
        sb.append(", vibrateTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Integer, Integer> LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZJ;
    }

    public C409300FuX() {
        this(1100L, null, 35L);
    }

    public C409300FuX(long j, Map<Integer, Integer> map, Long l) {
        this.LIZ = j;
        this.LIZIZ = map;
        this.LIZJ = l;
    }
}
