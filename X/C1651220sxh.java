package X;

import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sxh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651220sxh {
    public final IAssetsModel LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final C1651230sxi LIZLLL;
    public final String LJ;
    public final long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1651220sxh)) {
            return false;
        }
        C1651220sxh c1651220sxh = (C1651220sxh) obj;
        return Intrinsics.areEqual(this.LIZ, c1651220sxh.LIZ) && this.LIZIZ == c1651220sxh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1651220sxh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1651220sxh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1651220sxh.LJ) && this.LJFF == c1651220sxh.LJFF;
    }

    public final int hashCode() {
        IAssetsModel iAssetsModel = this.LIZ;
        int iHashCode = iAssetsModel == null ? 0 : iAssetsModel.hashCode();
        long j = this.LIZIZ;
        int iHashCode2 = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31;
        C1651230sxi c1651230sxi = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (c1651230sxi != null ? c1651230sxi.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31;
        long j2 = this.LJFF;
        return iHashCode3 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteAssetData(assetsModel=");
        sb.append(this.LIZ);
        sb.append(", assetId=");
        sb.append(this.LIZIZ);
        sb.append(", md5=");
        sb.append(this.LIZJ);
        sb.append(", assetsMd5Model=");
        sb.append(this.LIZLLL);
        sb.append(", filePath=");
        sb.append(this.LJ);
        sb.append(", interval=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1651220sxh(long j, String md5, C1651230sxi c1651230sxi, String filePath, long j2, int i) {
        j = (i & 2) != 0 ? 0L : j;
        c1651230sxi = (i & 8) != 0 ? null : c1651230sxi;
        filePath = (i & 16) != 0 ? "" : filePath;
        j2 = (i & 32) != 0 ? 0L : j2;
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = null;
        this.LIZIZ = j;
        this.LIZJ = md5;
        this.LIZLLL = c1651230sxi;
        this.LJ = filePath;
        this.LJFF = j2;
    }
}
