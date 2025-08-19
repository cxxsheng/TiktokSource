package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ftl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408820Ftl {
    public final Map<String, String> LIZ;
    public final long LIZIZ;
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408820Ftl)) {
            return false;
        }
        C408820Ftl c408820Ftl = (C408820Ftl) obj;
        return Intrinsics.areEqual(this.LIZ, c408820Ftl.LIZ) && this.LIZIZ == c408820Ftl.LIZIZ && Intrinsics.areEqual(this.LIZJ, c408820Ftl.LIZJ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        int iHashCode = map == null ? 0 : map.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, String> map2 = this.LIZJ;
        return i + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicLinkInfo(logMap=");
        sb.append(this.LIZ);
        sb.append(", channelId=");
        sb.append(this.LIZIZ);
        sb.append(", battleParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408820Ftl(Map<String, String> map, long j, Map<String, String> map2) {
        this.LIZ = map;
        this.LIZIZ = j;
        this.LIZJ = map2;
    }
}
