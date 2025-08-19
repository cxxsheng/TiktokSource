package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13Ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20014813Ct {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20014813Ct)) {
            return false;
        }
        C20014813Ct c20014813Ct = (C20014813Ct) obj;
        return Intrinsics.areEqual(this.LIZ, c20014813Ct.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20014813Ct.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20014813Ct.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        JSONObject jSONObject = this.LIZJ;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeatureSchemaV2Feature(featureName=");
        sb.append(this.LIZ);
        sb.append(", businessName=");
        sb.append(this.LIZIZ);
        sb.append(", queryContext=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20014813Ct(String featureName, String businessName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        this.LIZ = featureName;
        this.LIZIZ = businessName;
        this.LIZJ = jSONObject;
    }
}
