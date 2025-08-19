package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CZV, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZV {
    public final Map<String, String> LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;

    public C0CZV() {
        this(null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZV)) {
            return false;
        }
        C0CZV c0czv = (C0CZV) obj;
        c0czv.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LIZ, c0czv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0czv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0czv.LIZJ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        JSONObject jSONObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBlenderContextCreatorModel(containerBaseActionProvider=");
        sb.append((Object) null);
        sb.append(", performanceInitLog=");
        sb.append(this.LIZ);
        sb.append(", settingsPrefetchConfig=");
        sb.append(this.LIZIZ);
        sb.append(", storageCacheKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CZV(Map map, JSONObject jSONObject, String str, int i) {
        map = (i & 2) != 0 ? null : map;
        jSONObject = (i & 4) != 0 ? null : jSONObject;
        str = (i & 8) != 0 ? null : str;
        this.LIZ = map;
        this.LIZIZ = jSONObject;
        this.LIZJ = str;
    }
}
