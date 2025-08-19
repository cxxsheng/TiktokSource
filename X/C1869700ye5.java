package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ye5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869700ye5 {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Map<String, Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1869700ye5)) {
            return false;
        }
        C1869700ye5 c1869700ye5 = (C1869700ye5) obj;
        return Intrinsics.areEqual(this.LIZ, c1869700ye5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1869700ye5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1869700ye5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1869700ye5.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZLLL;
        return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentInfo(componentName=");
        sb.append(this.LIZ);
        sb.append(", rootNodeId=");
        sb.append(this.LIZIZ);
        sb.append(", props=");
        sb.append(this.LIZJ);
        sb.append(", data=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1869700ye5(String componentName, String str, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.LIZ = componentName;
        this.LIZIZ = str;
        this.LIZJ = map;
        this.LIZLLL = map2;
    }
}
