package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087K, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087K {

    @SerializedName("domain_list")
    public final C0MZ4[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C087K) && Intrinsics.areEqual(this.LIZ, ((C087K) obj).LIZ);
    }

    public final int hashCode() {
        C0MZ4[] c0mz4Arr = this.LIZ;
        if (c0mz4Arr == null) {
            return 0;
        }
        return Arrays.hashCode(c0mz4Arr);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMDoShineConfig(videoConfigList=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0MZ4[] LIZ() {
        return this.LIZ;
    }

    public C087K() {
        this(null);
    }

    public C087K(C0MZ4[] c0mz4Arr) {
        this.LIZ = c0mz4Arr;
    }
}
