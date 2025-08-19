package com.bytedance.android.ec.model.clientai;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SimpleFeatureQuery {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final SimpleFeatureReturnType LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimpleFeatureQuery)) {
            return false;
        }
        SimpleFeatureQuery simpleFeatureQuery = (SimpleFeatureQuery) obj;
        return Intrinsics.areEqual(this.LIZ, simpleFeatureQuery.LIZ) && Intrinsics.areEqual(this.LIZIZ, simpleFeatureQuery.LIZIZ) && Intrinsics.areEqual(this.LIZJ, simpleFeatureQuery.LIZJ) && this.LIZLLL == simpleFeatureQuery.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        JSONObject jSONObject = this.LIZJ;
        return ((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleFeatureQuery(featureName=");
        sb.append(this.LIZ);
        sb.append(", businessName=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(", returnType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBusinessName() {
        return this.LIZIZ;
    }

    public final String getFeatureName() {
        return this.LIZ;
    }

    public final JSONObject getParams() {
        return this.LIZJ;
    }

    public final SimpleFeatureReturnType getReturnType() {
        return this.LIZLLL;
    }

    public SimpleFeatureQuery(String featureName, String businessName, JSONObject jSONObject, SimpleFeatureReturnType returnType) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        this.LIZ = featureName;
        this.LIZIZ = businessName;
        this.LIZJ = jSONObject;
        this.LIZLLL = returnType;
    }
}
