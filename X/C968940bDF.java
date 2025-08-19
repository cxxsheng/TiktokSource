package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bDF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968940bDF implements InterfaceC19618611iX {
    public final JSONObject LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C968940bDF) && Intrinsics.areEqual(this.LIZ, ((C968940bDF) obj).LIZ);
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
        sb.append("StructureState(structure=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968940bDF() {
        this(null);
    }

    public C968940bDF(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }
}
