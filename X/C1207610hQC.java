package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207610hQC {

    @SerializedName("model_name")
    public String LIZ;

    @SerializedName("is_deep_mode")
    public Boolean LIZIZ;

    @SerializedName("enable_deep_search")
    public Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1207610hQC)) {
            return false;
        }
        C1207610hQC c1207610hQC = (C1207610hQC) obj;
        return Intrinsics.areEqual(this.LIZ, c1207610hQC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1207610hQC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1207610hQC.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ModelConfig(modelName=");
        sb.append(this.LIZ);
        sb.append(", isDeepMode=");
        sb.append(this.LIZIZ);
        sb.append(", enableDeepSearch=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public C1207610hQC() {
        this(null, null, null);
    }

    public C1207610hQC(String str, Boolean bool, Boolean bool2) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
    }
}
