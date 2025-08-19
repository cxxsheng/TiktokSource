package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kiq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529450Kiq {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("is_open")
    public final Boolean LIZIZ;

    @SerializedName("is_open_memory")
    public final Boolean LIZJ;

    @SerializedName("feature_enable")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C529450Kiq)) {
            return false;
        }
        C529450Kiq c529450Kiq = (C529450Kiq) obj;
        return Intrinsics.areEqual(this.LIZ, c529450Kiq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c529450Kiq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c529450Kiq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c529450Kiq.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        return iHashCode3 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggrBasicInfoResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", isOpen=");
        sb.append(this.LIZIZ);
        sb.append(", isOpenMemory=");
        sb.append(this.LIZJ);
        sb.append(", featureEnable=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZJ;
    }

    public C529450Kiq() {
        this(null, null, null, null);
    }

    public C529450Kiq(Integer num, Boolean bool, Boolean bool2, Boolean bool3) {
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = bool3;
    }
}
