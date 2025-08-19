package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mJT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395640mJT {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1395640mJT)) {
            return false;
        }
        C1395640mJT c1395640mJT = (C1395640mJT) obj;
        return Intrinsics.areEqual(this.LIZ, c1395640mJT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1395640mJT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1395640mJT.LIZJ) && this.LIZLLL == c1395640mJT.LIZLLL && Intrinsics.areEqual(this.LJ, c1395640mJT.LJ) && this.LJFF == c1395640mJT.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        return ((((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAlbumItem(coverPath=");
        sb.append(this.LIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZIZ);
        sb.append(", coverAssetId=");
        sb.append(this.LIZJ);
        sb.append(", id=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(", selected=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1395640mJT(long j, String str, String str2, String coverAssetId, String title) {
        Intrinsics.checkNotNullParameter(coverAssetId, "coverAssetId");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = coverAssetId;
        this.LIZLLL = j;
        this.LJ = title;
        this.LJFF = false;
    }
}
