package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CZU, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZU {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZU)) {
            return false;
        }
        C0CZU c0czu = (C0CZU) obj;
        return Intrinsics.areEqual(this.LIZ, c0czu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0czu.LIZIZ);
    }

    public final int hashCode() {
        JSONObject jSONObject = this.LIZ;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        JSONObject jSONObject2 = this.LIZIZ;
        return iHashCode + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReloadApiConfig(data=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CZU() {
        this(null, null);
    }

    public C0CZU(JSONObject jSONObject, JSONObject jSONObject2) {
        this.LIZ = jSONObject;
        this.LIZIZ = jSONObject2;
    }
}
