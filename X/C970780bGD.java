package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0bGD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970780bGD {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final JSONArray LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970780bGD)) {
            return false;
        }
        C970780bGD c970780bGD = (C970780bGD) obj;
        return Intrinsics.areEqual(this.LIZ, c970780bGD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c970780bGD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c970780bGD.LIZJ);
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

    public C970780bGD(JSONObject jSONObject, String url, JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = jSONObject;
        this.LIZJ = jSONArray;
    }
}
