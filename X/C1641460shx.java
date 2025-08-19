package X;

import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0shx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641460shx {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, InterfaceC1418390muA<Object, Object>> LIZJ;
    public final Map<String, BaseStatelessMethod<Object, Object>> LIZLLL;
    public final boolean LJ;
    public final C1641510si2 LJFF;

    public C1641460shx() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1641460shx)) {
            return false;
        }
        C1641460shx c1641460shx = (C1641460shx) obj;
        return Intrinsics.areEqual(this.LIZ, c1641460shx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1641460shx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1641460shx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1641460shx.LIZLLL) && this.LJ == c1641460shx.LJ && Intrinsics.areEqual(this.LJFF, c1641460shx.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, InterfaceC1418390muA<Object, Object>> map2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, BaseStatelessMethod<Object, Object>> map3 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        C1641510si2 c1641510si2 = this.LJFF;
        return iHashCode4 + (c1641510si2 != null ? c1641510si2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxViewParam(schema=");
        sb.append(this.LIZ);
        sb.append(", schemaParams=");
        sb.append(this.LIZIZ);
        sb.append(", jsbMethods=");
        sb.append(this.LIZJ);
        sb.append(", jsbStatelessMethods=");
        sb.append(this.LIZLLL);
        sb.append(", enableCanvas=");
        sb.append(this.LJ);
        sb.append(", callback=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1641460shx(String schema, Map map, C1641470shy c1641470shy) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = schema;
        this.LIZIZ = map;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = true;
        this.LJFF = c1641470shy;
    }
}
