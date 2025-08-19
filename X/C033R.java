package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.033R, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C033R {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C033R)) {
            return false;
        }
        C033R c033r = (C033R) obj;
        return Intrinsics.areEqual(this.LIZ, c033r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c033r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c033r.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LIZJ;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizProcessResult(result=");
        sb.append(this.LIZ);
        sb.append(", lifeMobParams=");
        sb.append(this.LIZIZ);
        sb.append(", extraMobParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C033R(String str, Map<String, String> map, Map<String, String> map2) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = map2;
    }
}
