package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271791DpG {
    public final Bitmap LIZ;
    public final Rect LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;
    public final Rect LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2271791DpG)) {
            return false;
        }
        C2271791DpG c2271791DpG = (C2271791DpG) obj;
        return Intrinsics.areEqual(this.LIZ, c2271791DpG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2271791DpG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2271791DpG.LIZJ) && this.LIZLLL == c2271791DpG.LIZLLL && Intrinsics.areEqual(this.LJ, c2271791DpG.LJ) && this.LJFF == c2271791DpG.LJFF && this.LJI == c2271791DpG.LJI && Intrinsics.areEqual(this.LJII, c2271791DpG.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2271791DpG.LJIIIIZZ);
    }

    public final int hashCode() {
        Bitmap bitmap = this.LIZ;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Rect rect = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (rect == null ? 0 : rect.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        int iHashCode3 = (((((((((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31;
        Rect rect2 = this.LJIIIIZZ;
        return iHashCode3 + (rect2 != null ? rect2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisionSearchSharedConfig(bitmap=");
        sb.append(this.LIZ);
        sb.append(", videoRect=");
        sb.append(this.LIZIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZJ);
        sb.append(", playTime=");
        sb.append(this.LIZLLL);
        sb.append(", sessionId=");
        sb.append(this.LJ);
        sb.append(", screenHeight=");
        sb.append(this.LJFF);
        sb.append(", screenWidth=");
        sb.append(this.LJI);
        sb.append(", aweme=");
        sb.append(this.LJII);
        sb.append(", startRect=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2271791DpG(String awemeId, long j, String sessionId, int i, int i2, String aweme) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = awemeId;
        this.LIZLLL = j;
        this.LJ = sessionId;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = aweme;
        this.LJIIIIZZ = null;
    }
}
