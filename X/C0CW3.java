package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CW3, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CW3 {
    public final Map<String, String> LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CW3)) {
            return false;
        }
        C0CW3 c0cw3 = (C0CW3) obj;
        return Intrinsics.areEqual(this.LIZ, c0cw3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cw3.LIZIZ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeMallPoiAnchorEventDeps(trackData=");
        sb.append(this.LIZ);
        sb.append(", drawOrder=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CW3(Integer num, Map map) {
        this.LIZ = map;
        this.LIZIZ = num;
    }
}
