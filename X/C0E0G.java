package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E0G, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E0G {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0E0G)) {
            return false;
        }
        C0E0G c0e0g = (C0E0G) obj;
        return Intrinsics.areEqual(this.LIZ, c0e0g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0e0g.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0e0g.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderCommonEventChain(eventName=");
        sb.append(this.LIZ);
        sb.append(", nodeKey=");
        sb.append(this.LIZIZ);
        sb.append(", fields=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0E0G(String str, String str2, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
    }
}
