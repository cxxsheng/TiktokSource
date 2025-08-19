package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918760zvD {

    @SerializedName("video_bottom_mask_optimize_nocap")
    public final Boolean LIZ;

    @SerializedName("video_bottom_mask_optimize_withcap")
    public final Boolean LIZIZ;

    @SerializedName("video_bottom_mask_optimize_owner")
    public final Boolean LIZJ;

    @SerializedName("video_bottom_mask_optimize_icon")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918760zvD)) {
            return false;
        }
        C1918760zvD c1918760zvD = (C1918760zvD) obj;
        return Intrinsics.areEqual(this.LIZ, c1918760zvD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918760zvD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1918760zvD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1918760zvD.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LIZLLL;
        return iHashCode3 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AWENewFeedVideoMaskConfig(maskHeightOptimizeNoCap=");
        sb.append(this.LIZ);
        sb.append(", maskHeightOptimizeWithCap=");
        sb.append(this.LIZIZ);
        sb.append(", maskHeightOptimizeOwner=");
        sb.append(this.LIZJ);
        sb.append(", maskHeightOptimizeIcon=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C1918760zvD() {
        this(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
    }

    public C1918760zvD(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = bool4;
    }
}
