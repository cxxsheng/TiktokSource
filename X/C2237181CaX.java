package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1CaX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237181CaX {
    public final C2237351Cao LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;
    public int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2237181CaX)) {
            return false;
        }
        C2237181CaX c2237181CaX = (C2237181CaX) obj;
        return Intrinsics.areEqual(this.LIZ, c2237181CaX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2237181CaX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2237181CaX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2237181CaX.LIZLLL) && this.LJ == c2237181CaX.LJ;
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

    public C2237181CaX(C2237351Cao traceMeta, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        this.LIZ = traceMeta;
        this.LIZIZ = jSONObject;
        this.LIZJ = jSONObject2;
        this.LIZLLL = jSONObject3;
        this.LJ = 0;
    }
}
