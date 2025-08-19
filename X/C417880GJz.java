package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417880GJz {
    public final Map<String, Object> LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Map<String, Object> LIZLLL;

    public C417880GJz() {
        this(null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C417880GJz)) {
            return false;
        }
        C417880GJz c417880GJz = (C417880GJz) obj;
        return Intrinsics.areEqual(this.LIZ, c417880GJz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c417880GJz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c417880GJz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c417880GJz.LIZLLL);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Object> map2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.LIZJ;
        return ((iHashCode2 + (map3 != null ? map3.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnifyLoadingMobConfig(enterLoadingMob=");
        sb.append(this.LIZ);
        sb.append(", exitLoadingMob=");
        sb.append(this.LIZIZ);
        sb.append(", aiProcessAllMob=");
        sb.append(this.LIZJ);
        sb.append(", aiExtraMapMob=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C417880GJz(Map map, Map map2, Map map3, int i) {
        map = (i & 1) != 0 ? null : map;
        map2 = (i & 2) != 0 ? null : map2;
        map3 = (i & 4) != 0 ? null : map3;
        LinkedHashMap aiExtraMapMob = (i & 8) != 0 ? new LinkedHashMap() : null;
        Intrinsics.checkNotNullParameter(aiExtraMapMob, "aiExtraMapMob");
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = map3;
        this.LIZLLL = aiExtraMapMob;
    }
}
