package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0GvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435290GvM {
    public final JSONObject LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C435290GvM) && Intrinsics.areEqual(this.LIZ, ((C435290GvM) obj).LIZ);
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
        sb.append("BasicConfigModel(conf=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C435290GvM() {
        this(null);
    }

    public C435290GvM(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }
}
