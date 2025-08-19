package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21031017Bp {
    public final RectF LIZ;
    public final boolean LIZIZ;
    public final Integer LIZJ;
    public final boolean LIZLLL;
    public final Matrix LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21031017Bp)) {
            return false;
        }
        C21031017Bp c21031017Bp = (C21031017Bp) obj;
        return Intrinsics.areEqual(this.LIZ, c21031017Bp.LIZ) && this.LIZIZ == c21031017Bp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21031017Bp.LIZJ) && this.LIZLLL == c21031017Bp.LIZLLL && Intrinsics.areEqual(this.LJ, c21031017Bp.LJ) && Intrinsics.areEqual(this.LJFF, c21031017Bp.LJFF);
    }

    public final int hashCode() {
        RectF rectF = this.LIZ;
        int iHashCode = (((rectF == null ? 0 : rectF.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Integer num = this.LIZJ;
        return ((((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraStreamRenderDataInner(contentInScreen=");
        sb.append(this.LIZ);
        sb.append(", needBackGround=");
        sb.append(this.LIZIZ);
        sb.append(", version=");
        sb.append(this.LIZJ);
        sb.append(", isPortrait=");
        sb.append(this.LIZLLL);
        sb.append(", gridMatrix=");
        sb.append(this.LJ);
        sb.append(", seiRaw=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21031017Bp(RectF rectF, boolean z, Integer num, boolean z2, Matrix gridMatrix, String seiRaw) {
        Intrinsics.checkNotNullParameter(gridMatrix, "gridMatrix");
        Intrinsics.checkNotNullParameter(seiRaw, "seiRaw");
        this.LIZ = rectF;
        this.LIZIZ = z;
        this.LIZJ = num;
        this.LIZLLL = z2;
        this.LJ = gridMatrix;
        this.LJFF = seiRaw;
    }
}
