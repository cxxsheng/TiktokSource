package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0UVG, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVG {
    public final JSONObject LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UVG) && Intrinsics.areEqual(this.LIZ, ((C0UVG) obj).LIZ);
    }

    public final int hashCode() {
        JSONObject jSONObject = this.LIZ;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InferInputData(params=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UVG(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }
}
