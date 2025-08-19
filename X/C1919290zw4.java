package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919290zw4 {

    @SerializedName("refresh_interval_fc_config")
    public final C1919300zw5 LIZ;

    @SerializedName("no_click_exit_fc_config")
    public final C1919280zw3 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919290zw4)) {
            return false;
        }
        C1919290zw4 c1919290zw4 = (C1919290zw4) obj;
        return Intrinsics.areEqual(this.LIZ, c1919290zw4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919290zw4.LIZIZ);
    }

    public final int hashCode() {
        C1919300zw5 c1919300zw5 = this.LIZ;
        int iHashCode = (c1919300zw5 == null ? 0 : c1919300zw5.hashCode()) * 31;
        C1919280zw3 c1919280zw3 = this.LIZIZ;
        return iHashCode + (c1919280zw3 != null ? c1919280zw3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedDotWrapperFreqControlConfig(refreshIntervalFc=");
        sb.append(this.LIZ);
        sb.append(", noClickExitFc=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1919280zw3 LIZ() {
        return this.LIZIZ;
    }

    public final C1919300zw5 LIZIZ() {
        return this.LIZ;
    }

    public C1919290zw4() {
        this(null, null);
    }

    public C1919290zw4(C1919300zw5 c1919300zw5, C1919280zw3 c1919280zw3) {
        this.LIZ = c1919300zw5;
        this.LIZIZ = c1919280zw3;
    }
}
