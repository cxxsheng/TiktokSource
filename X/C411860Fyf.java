package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Fyf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411860Fyf {
    public final Map<String, JSONArray> LIZ;
    public final Map<String, JSONObject> LIZIZ;
    public final JSONObject LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C411860Fyf)) {
            return false;
        }
        C411860Fyf c411860Fyf = (C411860Fyf) obj;
        return Intrinsics.areEqual(this.LIZ, c411860Fyf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c411860Fyf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c411860Fyf.LIZJ);
    }

    public final int hashCode() {
        Map<String, JSONArray> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, JSONObject> map2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        return iHashCode2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigWithSwitchLazy(contentJson=");
        sb.append(this.LIZ);
        sb.append(", contentV2Json=");
        sb.append(this.LIZIZ);
        sb.append(", settingsJson=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C411860Fyf(Map map, JSONObject jSONObject, Map map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = jSONObject;
    }
}
