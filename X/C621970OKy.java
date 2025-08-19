package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621970OKy {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C621970OKy)) {
            return false;
        }
        C621970OKy c621970OKy = (C621970OKy) obj;
        return Intrinsics.areEqual(this.LIZ, c621970OKy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c621970OKy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c621970OKy.LIZJ);
    }

    public final int hashCode() {
        JSONObject jSONObject = this.LIZ;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        JSONObject jSONObject2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.LIZJ;
        return iHashCode2 + (jSONObject3 != null ? jSONObject3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECImageFrescoTraceData(category=");
        sb.append(this.LIZ);
        sb.append(", metric=");
        sb.append(this.LIZIZ);
        sb.append(", extraLog=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C621970OKy(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.LIZ = jSONObject;
        this.LIZIZ = jSONObject2;
        this.LIZJ = jSONObject3;
    }
}
