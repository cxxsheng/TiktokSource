package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0opR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1492340opR {
    public final C1490100olp LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1492340opR)) {
            return false;
        }
        C1492340opR c1492340opR = (C1492340opR) obj;
        return Intrinsics.areEqual(this.LIZ, c1492340opR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1492340opR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1492340opR.LIZJ);
    }

    public final int hashCode() {
        C1490100olp c1490100olp = this.LIZ;
        int iHashCode = (c1490100olp == null ? 0 : c1490100olp.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiListInfoChooseEvent(info=");
        sb.append(this.LIZ);
        sb.append(", scenes=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1492340opR(C1490100olp c1490100olp, String str, Map<String, String> map) {
        this.LIZ = c1490100olp;
        this.LIZIZ = str;
        this.LIZJ = map;
    }
}
