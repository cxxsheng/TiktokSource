package X;

import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472110IWo {
    public final InputStream LIZ;
    public final long LIZIZ;
    public final BdpNetworkMetric LIZJ;
    public final boolean LIZLLL;
    public final Runnable LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C472110IWo)) {
            return false;
        }
        C472110IWo c472110IWo = (C472110IWo) obj;
        return Intrinsics.areEqual(this.LIZ, c472110IWo.LIZ) && this.LIZIZ == c472110IWo.LIZIZ && Intrinsics.areEqual(this.LIZJ, c472110IWo.LIZJ) && this.LIZLLL == c472110IWo.LIZLLL && Intrinsics.areEqual(this.LJ, c472110IWo.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        BdpNetworkMetric bdpNetworkMetric = this.LIZJ;
        int iHashCode2 = (((i + (bdpNetworkMetric == null ? 0 : bdpNetworkMetric.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Runnable runnable = this.LJ;
        return iHashCode2 + (runnable != null ? runnable.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PkgResponse(inputStream=");
        sb.append(this.LIZ);
        sb.append(", contentLength=");
        sb.append(this.LIZIZ);
        sb.append(", networkMetric=");
        sb.append(this.LIZJ);
        sb.append(", isSttpkg=");
        sb.append(this.LIZLLL);
        sb.append(", metricTask=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C472110IWo(InputStream inputStream, long j, BdpNetworkMetric bdpNetworkMetric, boolean z) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        this.LIZ = inputStream;
        this.LIZIZ = j;
        this.LIZJ = bdpNetworkMetric;
        this.LIZLLL = z;
        this.LJ = null;
    }
}
