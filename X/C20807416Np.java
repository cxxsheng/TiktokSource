package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20807416Np {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("prefetch_expired_delay_time")
    public final long LIZIZ;

    @SerializedName("support_layout")
    public final Map<String, List<String>> LIZJ;

    @SerializedName("support_lynx_nodes")
    public final Map<String, C967790bBO> LIZLLL;

    @SerializedName("delivery_shelf_tags")
    public final List<String> LJ;

    @SerializedName("page_struct_opt")
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20807416Np)) {
            return false;
        }
        C20807416Np c20807416Np = (C20807416Np) obj;
        return this.LIZ == c20807416Np.LIZ && this.LIZIZ == c20807416Np.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20807416Np.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20807416Np.LIZLLL) && Intrinsics.areEqual(this.LJ, c20807416Np.LJ) && this.LJFF == c20807416Np.LJFF;
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, List<String>> map = this.LIZJ;
        int iHashCode = (i2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, C967790bBO> map2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        List<String> list = this.LJ;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeliveryGoodsDetailPrefetchConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", prefetchExpiredDelayTime=");
        sb.append(this.LIZIZ);
        sb.append(", supportLayout=");
        sb.append(this.LIZJ);
        sb.append(", supportLynxNodes=");
        sb.append(this.LIZLLL);
        sb.append(", deliveryShelfTags=");
        sb.append(this.LJ);
        sb.append(", pageStructOpt=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final Map<String, List<String>> LIZLLL() {
        return this.LIZJ;
    }

    public final Map<String, C967790bBO> LJ() {
        return this.LIZLLL;
    }

    public C20807416Np() {
        this(false, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, null, null, null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20807416Np(boolean z, long j, Map<String, ? extends List<String>> map, Map<String, C967790bBO> map2, List<String> list, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = list;
        this.LJFF = z2;
    }
}
