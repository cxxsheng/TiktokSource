package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NHN, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NHN {

    @SerializedName("version")
    public final String LIZ;

    @SerializedName("project")
    public final String LIZIZ;

    @SerializedName("rules")
    public final JSONObject LIZJ;

    @SerializedName("prefetch_apis")
    public final JSONObject LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NHN)) {
            return false;
        }
        C0NHN c0nhn = (C0NHN) obj;
        return Intrinsics.areEqual(this.LIZ, c0nhn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nhn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nhn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nhn.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.LIZLLL;
        return iHashCode3 + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativePreFetchConfig(version=");
        sb.append(this.LIZ);
        sb.append(", project=");
        sb.append(this.LIZIZ);
        sb.append(", rules=");
        sb.append(this.LIZJ);
        sb.append(", prefetchApis=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JSONObject LIZ() {
        return this.LIZLLL;
    }

    public final JSONObject LIZIZ() {
        return this.LIZJ;
    }

    public C0NHN() {
        this(null, null, null, null);
    }

    public C0NHN(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = jSONObject;
        this.LIZLLL = jSONObject2;
    }
}
