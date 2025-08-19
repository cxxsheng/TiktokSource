package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C901803Xp {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final Map<String, String> LIZLLL;

    public C901803Xp() {
        this(null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C901803Xp)) {
            return false;
        }
        C901803Xp c901803Xp = (C901803Xp) obj;
        return Intrinsics.areEqual(this.LIZ, c901803Xp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c901803Xp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c901803Xp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c901803Xp.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LIZLLL;
        return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestApiDslConfig(url=");
        sb.append(this.LIZ);
        sb.append(", method=");
        sb.append(this.LIZIZ);
        sb.append(", headers=");
        sb.append(this.LIZJ);
        sb.append(", params=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C901803Xp(String url, String str, Map map, int i) {
        url = (i & 1) != 0 ? "" : url;
        str = (i & 2) != 0 ? "" : str;
        map = (i & 8) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = str;
        this.LIZJ = null;
        this.LIZLLL = map;
    }
}
