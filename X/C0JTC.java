package X;

import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.prefetch.PrefetchDetail;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JTC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JTC {
    public final PrefetchDetail LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final BdpDownloadResponse LIZLLL;
    public final File LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0JTC)) {
            return false;
        }
        C0JTC c0jtc = (C0JTC) obj;
        return this.LIZ == c0jtc.LIZ && this.LIZIZ == c0jtc.LIZIZ && this.LIZJ == c0jtc.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0jtc.LIZLLL) && Intrinsics.areEqual(this.LJ, c0jtc.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        BdpDownloadResponse bdpDownloadResponse = this.LIZLLL;
        int iHashCode2 = (iHashCode + (bdpDownloadResponse == null ? 0 : bdpDownloadResponse.hashCode())) * 31;
        File file = this.LJ;
        return iHashCode2 + (file != null ? file.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefetchResult(detail=");
        sb.append(this.LIZ);
        sb.append(", hitPrefetchCache=");
        sb.append(this.LIZIZ);
        sb.append(", prefetchCacheFirstHit=");
        sb.append(this.LIZJ);
        sb.append(", response=");
        sb.append(this.LIZLLL);
        sb.append(", targetFile=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0JTC(PrefetchDetail detail, boolean z, BdpDownloadResponse bdpDownloadResponse, File file) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.LIZ = detail;
        this.LIZIZ = z;
        this.LIZJ = false;
        this.LIZLLL = bdpDownloadResponse;
        this.LJ = file;
    }
}
