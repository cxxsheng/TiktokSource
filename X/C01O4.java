package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01O4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01O4 {
    public final Long LIZ;
    public final Map<String, Long> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01O4)) {
            return false;
        }
        C01O4 c01o4 = (C01O4) obj;
        return Intrinsics.areEqual(this.LIZ, c01o4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01o4.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Map<String, Long> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityTimeStepCacheData(roomId=");
        sb.append(this.LIZ);
        sb.append(", timeStepMap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01O4(Long l, Map<String, Long> map) {
        this.LIZ = l;
        this.LIZIZ = map;
    }
}
