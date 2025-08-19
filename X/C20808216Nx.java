package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20808216Nx {

    @SerializedName("enable_cache")
    public final boolean LIZ;

    @SerializedName("enable_live_prefetch")
    public final boolean LIZIZ;

    @SerializedName("allow_cache_node_tag_list")
    public final String[] LIZJ;

    @SerializedName("data_expired_delay_time")
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20808216Nx)) {
            return false;
        }
        C20808216Nx c20808216Nx = (C20808216Nx) obj;
        return this.LIZ == c20808216Nx.LIZ && this.LIZIZ == c20808216Nx.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20808216Nx.LIZJ) && this.LIZLLL == c20808216Nx.LIZLLL;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String[] strArr = this.LIZJ;
        int iHashCode = strArr == null ? 0 : Arrays.hashCode(strArr);
        long j = this.LIZLLL;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeliveryGoodsDetailCacheConfig(enableCache=");
        sb.append(this.LIZ);
        sb.append(", enableLivePrefetch=");
        sb.append(this.LIZIZ);
        sb.append(", allowList=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", dataExpiredDelayTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C20808216Nx() {
        this(false, false, null, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
    }

    public C20808216Nx(boolean z, boolean z2, String[] strArr, long j) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = strArr;
        this.LIZLLL = j;
    }
}
