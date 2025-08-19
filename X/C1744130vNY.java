package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744130vNY {
    public final String LIZ;
    public final Integer LIZIZ;
    public final C1724660us9 LIZJ;
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1744130vNY)) {
            return false;
        }
        C1744130vNY c1744130vNY = (C1744130vNY) obj;
        return Intrinsics.areEqual(this.LIZ, c1744130vNY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1744130vNY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1744130vNY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1744130vNY.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        C1724660us9 c1724660us9 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1724660us9 == null ? 0 : c1724660us9.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckContext(cid=");
        sb.append(this.LIZ);
        sb.append(", msgType=");
        sb.append(this.LIZIZ);
        sb.append(", messageMobParams=");
        sb.append(this.LIZJ);
        sb.append(", ext=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1744130vNY(String cid, Integer num, C1724660us9 c1724660us9, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.LIZ = cid;
        this.LIZIZ = num;
        this.LIZJ = c1724660us9;
        this.LIZLLL = map;
    }
}
