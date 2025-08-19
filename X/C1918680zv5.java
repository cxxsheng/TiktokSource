package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918680zv5 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("top_timeout_gray_config")
    public final C1918670zv4 LIZIZ;

    @SerializedName("bottom_timeout_gray_config")
    public final C1918660zv3 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918680zv5)) {
            return false;
        }
        C1918680zv5 c1918680zv5 = (C1918680zv5) obj;
        return this.LIZ == c1918680zv5.LIZ && Intrinsics.areEqual(this.LIZIZ, c1918680zv5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1918680zv5.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C1918670zv4 c1918670zv4 = this.LIZIZ;
        int iHashCode = (i + (c1918670zv4 == null ? 0 : c1918670zv4.hashCode())) * 31;
        C1918660zv3 c1918660zv3 = this.LIZJ;
        return iHashCode + (c1918660zv3 != null ? c1918660zv3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AntiBurnTimeoutGrayConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", topTimeoutGrayConfig=");
        sb.append(this.LIZIZ);
        sb.append(", bottomTimeoutGrayConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1918660zv3 LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final C1918670zv4 LIZJ() {
        return this.LIZIZ;
    }

    public C1918680zv5() {
        this(false, null, null);
    }

    public C1918680zv5(boolean z, C1918670zv4 c1918670zv4, C1918660zv3 c1918660zv3) {
        this.LIZ = z;
        this.LIZIZ = c1918670zv4;
        this.LIZJ = c1918660zv3;
    }
}
