package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16P5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16P5 {

    @SerializedName("controlVisibilityByIndex")
    public final Boolean LIZ;

    @SerializedName("usingMergeApiForUpdateDataAndGlobalProps")
    public final Boolean LIZIZ;

    @SerializedName("threadStrategyForRendering")
    public final Integer LIZJ;

    @SerializedName("enableMultiAsyncThread")
    public final Boolean LIZLLL;

    @SerializedName("usingV2LynxView")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16P5)) {
            return false;
        }
        C16P5 c16p5 = (C16P5) obj;
        return Intrinsics.areEqual(this.LIZ, c16p5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16p5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16p5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16p5.LIZLLL) && Intrinsics.areEqual(this.LJ, c16p5.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJ;
        return iHashCode4 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxLoadConfig(controlVisibilityByIndex=");
        sb.append(this.LIZ);
        sb.append(", usingMergeApiForUpdateDataAndGlobalProps=");
        sb.append(this.LIZIZ);
        sb.append(", threadStrategyForRendering=");
        sb.append(this.LIZJ);
        sb.append(", enableMultiAsyncThread=");
        sb.append(this.LIZLLL);
        sb.append(", usingV2LynxView=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final Boolean LJ() {
        return this.LJ;
    }

    public C16P5() {
        this(Boolean.FALSE, Boolean.FALSE, null, Boolean.FALSE, Boolean.FALSE);
    }

    public C16P5(Boolean bool, Boolean bool2, Integer num, Boolean bool3, Boolean bool4) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = num;
        this.LIZLLL = bool3;
        this.LJ = bool4;
    }
}
