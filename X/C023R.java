package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.023R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C023R {
    public final String LIZ;
    public final C02GT LIZIZ;
    public final Map<String, String> LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C023R)) {
            return false;
        }
        C023R c023r = (C023R) obj;
        return Intrinsics.areEqual(this.LIZ, c023r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c023r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c023r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c023r.LIZLLL) && Intrinsics.areEqual(this.LJ, c023r.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlenderPrefetchParams(requestId=");
        sb.append(this.LIZ);
        sb.append(", configPath=");
        sb.append(this.LIZIZ);
        sb.append(", prefetchParams=");
        sb.append(this.LIZJ);
        sb.append(", enablePrefetch=");
        sb.append(this.LIZLLL);
        sb.append(", scene=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C023R(String requestId, C02GT configPath, Map map, String enablePrefetch) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(configPath, "configPath");
        Intrinsics.checkNotNullParameter(enablePrefetch, "enablePrefetch");
        this.LIZ = requestId;
        this.LIZIZ = configPath;
        this.LIZJ = map;
        this.LIZLLL = enablePrefetch;
        this.LJ = "instant_cart";
    }
}
