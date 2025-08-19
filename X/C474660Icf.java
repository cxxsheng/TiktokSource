package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0Icf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474660Icf {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final double LIZIZ;
    public final JSONArray LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C474660Icf)) {
            return false;
        }
        C474660Icf c474660Icf = (C474660Icf) obj;
        return Intrinsics.areEqual(this.LIZ, c474660Icf.LIZ) && Double.compare(this.LIZIZ, c474660Icf.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c474660Icf.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZIZ);
        int i = (iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        JSONArray jSONArray = this.LIZJ;
        return i + (jSONArray == null ? 0 : jSONArray.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ModelPolicyConfig(modelName=");
        sb.append(this.LIZ);
        sb.append(", threshold=");
        sb.append(this.LIZIZ);
        sb.append(", textFeature=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C474660Icf(String modelName, double d, JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        this.LIZ = modelName;
        this.LIZIZ = d;
        this.LIZJ = jSONArray;
    }
}
