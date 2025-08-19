package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NHM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NHM {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;
    public final JSONObject LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NHM)) {
            return false;
        }
        C0NHM c0nhm = (C0NHM) obj;
        return Intrinsics.areEqual(this.LIZ, c0nhm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nhm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nhm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nhm.LIZLLL) && Intrinsics.areEqual(this.LJ, c0nhm.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.LJ;
        return iHashCode4 + (jSONObject3 != null ? jSONObject3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallPreFetchConfig(version=");
        sb.append(this.LIZ);
        sb.append(", project=");
        sb.append(this.LIZIZ);
        sb.append(", rules=");
        sb.append(this.LIZJ);
        sb.append(", prefetchApis=");
        sb.append(this.LIZLLL);
        sb.append(", prefetchImages=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0NHM(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = jSONObject;
        this.LIZLLL = jSONObject2;
        this.LJ = jSONObject3;
    }
}
