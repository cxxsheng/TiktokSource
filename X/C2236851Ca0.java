package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ca0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236851Ca0 {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;
    public HashMap<String, Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2236851Ca0)) {
            return false;
        }
        C2236851Ca0 c2236851Ca0 = (C2236851Ca0) obj;
        return Intrinsics.areEqual(this.LIZ, c2236851Ca0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2236851Ca0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2236851Ca0.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZJ;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Message(eventName=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2236851Ca0(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = map;
        this.LIZJ = map2;
    }

    public /* synthetic */ C2236851Ca0(String str, Map map, Map map2, int i) {
        this(str, (i & 2) != 0 ? null : map, (i & 4) != 0 ? null : map2);
    }
}
