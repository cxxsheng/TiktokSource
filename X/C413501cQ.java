package X;

import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01cQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C413501cQ implements IEvent {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C413501cQ)) {
            return false;
        }
        C413501cQ c413501cQ = (C413501cQ) obj;
        return Intrinsics.areEqual(this.LIZ, c413501cQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c413501cQ.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        JSONObject jSONObject = this.LIZIZ;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantEvent(name=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final String getName() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final Object getParams() {
        return this.LIZIZ;
    }

    public C413501cQ(String name, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = jSONObject;
    }
}
