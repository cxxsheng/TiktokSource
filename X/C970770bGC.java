package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0bGC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970770bGC {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final JSONArray LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970770bGC)) {
            return false;
        }
        C970770bGC c970770bGC = (C970770bGC) obj;
        return Intrinsics.areEqual(this.LIZ, c970770bGC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c970770bGC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c970770bGC.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        JSONObject jSONObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONArray jSONArray = this.LIZJ;
        return iHashCode2 + (jSONArray != null ? jSONArray.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestTask(url=");
        sb.append(this.LIZ);
        sb.append(", header=");
        sb.append(this.LIZIZ);
        sb.append(", protocols=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C970770bGC(JSONObject jSONObject, String url, JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = jSONObject;
        this.LIZJ = jSONArray;
    }
}
