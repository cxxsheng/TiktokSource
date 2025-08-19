package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Jgw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502790Jgw {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final JSONObject LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C502790Jgw)) {
            return false;
        }
        C502790Jgw c502790Jgw = (C502790Jgw) obj;
        return Intrinsics.areEqual(this.LIZ, c502790Jgw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c502790Jgw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c502790Jgw.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        return iHashCode2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobData(name=");
        sb.append(this.LIZ);
        sb.append(", map=");
        sb.append(this.LIZIZ);
        sb.append(", json=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C502790Jgw(String name, Map<String, String> map, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = map;
        this.LIZJ = jSONObject;
    }
}
