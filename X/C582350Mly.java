package X;

import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C582350Mly {
    public final IECNativeHomeHost LIZ;
    public final ECHybridRecyclerView LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C582350Mly)) {
            return false;
        }
        C582350Mly c582350Mly = (C582350Mly) obj;
        return Intrinsics.areEqual(this.LIZ, c582350Mly.LIZ) && Intrinsics.areEqual(this.LIZIZ, c582350Mly.LIZIZ);
    }

    public final int hashCode() {
        IECNativeHomeHost iECNativeHomeHost = this.LIZ;
        int iHashCode = (iECNativeHomeHost == null ? 0 : iECNativeHomeHost.hashCode()) * 31;
        ECHybridRecyclerView eCHybridRecyclerView = this.LIZIZ;
        return iHashCode + (eCHybridRecyclerView != null ? eCHybridRecyclerView.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallRebuildCreateCacheConfig(host=");
        sb.append(this.LIZ);
        sb.append(", recyclerView=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C582350Mly(IECNativeHomeHost iECNativeHomeHost, ECHybridRecyclerView eCHybridRecyclerView) {
        this.LIZ = iECNativeHomeHost;
        this.LIZIZ = eCHybridRecyclerView;
    }
}
