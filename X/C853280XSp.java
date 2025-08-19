package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853280XSp {
    public final Map<String, Object> LIZ;
    public final Function0<Map<String, Object>> LIZIZ;
    public final Object LIZJ;
    public final Map<String, Object> LIZLLL;
    public boolean LJ;

    public C853280XSp() {
        this(null, null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C853280XSp)) {
            return false;
        }
        C853280XSp c853280XSp = (C853280XSp) obj;
        return Intrinsics.areEqual(this.LIZ, c853280XSp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c853280XSp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c853280XSp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c853280XSp.LIZLLL);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Function0<Map<String, Object>> function0 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        Object obj = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZLLL;
        return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideComponentParams(extraMobParams=");
        sb.append(this.LIZ);
        sb.append(", mobParamsCollector=");
        sb.append(this.LIZIZ);
        sb.append(", callerData=");
        sb.append(this.LIZJ);
        sb.append(", bizExtra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        Map<String, Object> mapEmptyMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> mapEmptyMap2 = this.LIZ;
        if (mapEmptyMap2 == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap2);
        Function0<Map<String, Object>> function0 = this.LIZIZ;
        if (function0 == null || (mapEmptyMap = function0.invoke()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        if (!(!linkedHashMap.isEmpty())) {
            return null;
        }
        return linkedHashMap;
    }

    public C853280XSp(Map map, Function0 function0, C2248311CsU c2248311CsU, Map map2, int i) {
        map = (i & 1) != 0 ? null : map;
        function0 = (i & 2) != 0 ? null : function0;
        c2248311CsU = (i & 4) != 0 ? null : c2248311CsU;
        map2 = (i & 8) != 0 ? null : map2;
        this.LIZ = map;
        this.LIZIZ = function0;
        this.LIZJ = c2248311CsU;
        this.LIZLLL = map2;
    }
}
