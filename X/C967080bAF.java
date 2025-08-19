package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967080bAF {

    @SerializedName("enable_check")
    public final boolean LIZ;

    @SerializedName("hosts")
    public final String[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967080bAF)) {
            return false;
        }
        C967080bAF c967080bAF = (C967080bAF) obj;
        return this.LIZ == c967080bAF.LIZ && Intrinsics.areEqual(this.LIZIZ, c967080bAF.LIZIZ);
    }

    public final int hashCode() {
        return ((this.LIZ ? 1231 : 1237) * 31) + Arrays.hashCode(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SafeHostConfig(isCheckEable=");
        sb.append(this.LIZ);
        sb.append(", hosts=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZIZ;
    }

    public C967080bAF() {
        this(false, C1IWT.LIZ);
    }

    public C967080bAF(boolean z, String[] hosts) {
        Intrinsics.checkNotNullParameter(hosts, "hosts");
        this.LIZ = z;
        this.LIZIZ = hosts;
    }
}
