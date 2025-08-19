package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CZZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZZ {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final Map<String, Object> LIZJ;

    public C0CZZ() {
        this((String) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZZ)) {
            return false;
        }
        C0CZZ c0czz = (C0CZZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0czz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0czz.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JSONObject jSONObject = this.LIZIZ;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HunterDynamicDataForApi(serverData=");
        sb.append(this.LIZ);
        sb.append(", clientData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0CZZ(String str, int i) {
        this((i & 1) != 0 ? null : str, (JSONObject) null);
    }

    public C0CZZ(String str, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
        this.LIZJ = new LinkedHashMap();
    }
}
