package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Rt4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714150Rt4 {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C714150Rt4)) {
            return false;
        }
        C714150Rt4 c714150Rt4 = (C714150Rt4) obj;
        return Intrinsics.areEqual(this.LIZ, c714150Rt4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c714150Rt4.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        JSONObject jSONObject = this.LIZIZ;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CubeBroadCastEvent(event=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C714150Rt4(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = jSONObject;
    }
}
