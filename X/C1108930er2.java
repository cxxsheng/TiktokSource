package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0er2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108930er2 {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;
    public final String LJ;
    public final Boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1108930er2)) {
            return false;
        }
        C1108930er2 c1108930er2 = (C1108930er2) obj;
        return Intrinsics.areEqual(this.LIZ, c1108930er2.LIZ) && this.LIZIZ == c1108930er2.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1108930er2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1108930er2.LIZLLL) && Intrinsics.areEqual(this.LJ, c1108930er2.LJ) && Intrinsics.areEqual(this.LJFF, c1108930er2.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJFF;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FePopupData(schema=");
        sb.append(this.LIZ);
        sb.append(", order=");
        sb.append(this.LIZIZ);
        sb.append(", biz_type=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(", sidebarBusinessId=");
        sb.append(this.LJ);
        sb.append(", bindSidebar=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1108930er2(int i, Boolean bool, String schema, String str, String str2, Map map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = schema;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = map;
        this.LJ = str2;
        this.LJFF = bool;
    }
}
