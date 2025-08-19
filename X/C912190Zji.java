package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Zji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912190Zji {
    public final JSONObject LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C912190Zji) && Intrinsics.areEqual(this.LIZ, ((C912190Zji) obj).LIZ);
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
        sb.append("InferOutputData(params=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C912190Zji(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }
}
