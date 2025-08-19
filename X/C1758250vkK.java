package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0vkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758250vkK {
    public final String LIZ = "poi_map_event_bottom_sheet_state_changed";
    public final JSONObject LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1758250vkK)) {
            return false;
        }
        C1758250vkK c1758250vkK = (C1758250vkK) obj;
        return Intrinsics.areEqual(this.LIZ, c1758250vkK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1758250vkK.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        JSONObject jSONObject = this.LIZIZ;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxEvent(name=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1758250vkK(JSONObject jSONObject) {
        this.LIZIZ = jSONObject;
    }
}
