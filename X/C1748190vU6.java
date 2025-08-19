package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vU6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748190vU6 {

    @SerializedName("bg_url")
    public String LIZ;

    @SerializedName("resource_config")
    public C1748200vU7 LIZIZ;

    @SerializedName("user_possession_info")
    public C01QF LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1748190vU6)) {
            return false;
        }
        C1748190vU6 c1748190vU6 = (C1748190vU6) obj;
        return Intrinsics.areEqual(this.LIZ, c1748190vU6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1748190vU6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1748190vU6.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1748200vU7 c1748200vU7 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1748200vU7 == null ? 0 : c1748200vU7.hashCode())) * 31;
        C01QF c01qf = this.LIZJ;
        return iHashCode2 + (c01qf != null ? c01qf.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatBubbleDetailInfo(bg=");
        sb.append(this.LIZ);
        sb.append(", bubbleResourceConfig=");
        sb.append(this.LIZIZ);
        sb.append(", userPossessionInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1748190vU6() {
        this(null, null, null);
    }

    public C1748190vU6(String str, C1748200vU7 c1748200vU7, C01QF c01qf) {
        this.LIZ = str;
        this.LIZIZ = c1748200vU7;
        this.LIZJ = c01qf;
    }
}
