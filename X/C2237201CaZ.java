package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1CaZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237201CaZ {
    public final C2237351Cao LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2237201CaZ)) {
            return false;
        }
        C2237201CaZ c2237201CaZ = (C2237201CaZ) obj;
        return Intrinsics.areEqual(this.LIZ, c2237201CaZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2237201CaZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2237201CaZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2237201CaZ.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        JSONObject jSONObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.LIZLLL;
        return iHashCode3 + (jSONObject3 != null ? jSONObject3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MonitorData(traceMeta=");
        sb.append(this.LIZ);
        sb.append(", category=");
        sb.append(this.LIZIZ);
        sb.append(", metric=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2237201CaZ(C2237351Cao traceMeta, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        this.LIZ = traceMeta;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = jSONObject;
    }
}
