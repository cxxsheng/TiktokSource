package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04J8, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04J8 extends C1128804Mx {
    public final Integer LIZ;
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04J8)) {
            return false;
        }
        C04J8 c04j8 = (C04J8) obj;
        return Intrinsics.areEqual(this.LIZ, c04j8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c04j8.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnTryUserCloseData(eventAction=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C04J8() {
        this(null, null);
    }

    public C04J8(Integer num, Map<String, String> map) {
        this.LIZ = num;
        this.LIZIZ = map;
    }
}
