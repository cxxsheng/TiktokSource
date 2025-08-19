package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1CaT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237141CaT {
    public final C2237341Can LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;
    public int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2237141CaT)) {
            return false;
        }
        C2237141CaT c2237141CaT = (C2237141CaT) obj;
        return Intrinsics.areEqual(this.LIZ, c2237141CaT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2237141CaT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2237141CaT.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2237141CaT.LIZLLL) && this.LJ == c2237141CaT.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        JSONObject jSONObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.LIZLLL;
        return ((iHashCode3 + (jSONObject3 != null ? jSONObject3.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TraceEvent(traceMeta=");
        sb.append(this.LIZ);
        sb.append(", category=");
        sb.append(this.LIZIZ);
        sb.append(", metric=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", size=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2237141CaT(C2237341Can traceMeta, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        this.LIZ = traceMeta;
        this.LIZIZ = jSONObject;
        this.LIZJ = jSONObject2;
        this.LIZLLL = jSONObject3;
        this.LJ = 0;
    }
}
