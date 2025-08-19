package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NI {

    @SerializedName("CachedCount")
    public final Integer LIZ;

    @SerializedName("Completed")
    public final Boolean LIZIZ;

    @SerializedName("CurrentCount")
    public final Integer LIZJ;

    @SerializedName("RequiredCount")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01NI)) {
            return false;
        }
        C01NI c01ni = (C01NI) obj;
        return Intrinsics.areEqual(this.LIZ, c01ni.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01ni.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01ni.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01ni.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FPlanShareVideoAction(CachedCount=");
        sb.append(this.LIZ);
        sb.append(", Completed=");
        sb.append(this.LIZIZ);
        sb.append(", CurrentCount=");
        sb.append(this.LIZJ);
        sb.append(", RequiredCount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01NI() {
        this(null, null, null, null);
    }

    public C01NI(Integer num, Boolean bool, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = num2;
        this.LIZLLL = num3;
    }
}
