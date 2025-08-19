package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01Zm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C397101Zm {
    public JSONObject LIZ = null;
    public Map<String, ? extends Object> LIZIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C397101Zm)) {
            return false;
        }
        C397101Zm c397101Zm = (C397101Zm) obj;
        return Intrinsics.areEqual(this.LIZ, c397101Zm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c397101Zm.LIZIZ);
    }

    public final int hashCode() {
        JSONObject jSONObject = this.LIZ;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        Map<String, ? extends Object> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalProps(globalInfo=");
        sb.append(this.LIZ);
        sb.append(", prefetchResponse=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
