package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21030917Bo {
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
        if (!(obj instanceof C21030917Bo)) {
            return false;
        }
        C21030917Bo c21030917Bo = (C21030917Bo) obj;
        return Intrinsics.areEqual(this.LIZ, c21030917Bo.LIZ) && this.LIZIZ == c21030917Bo.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21030917Bo.LIZJ) && this.LIZLLL == c21030917Bo.LIZLLL && Intrinsics.areEqual(this.LJ, c21030917Bo.LJ) && Intrinsics.areEqual(this.LJFF, c21030917Bo.LJFF);
    }

    public final int hashCode() {
        RectF rectF = this.LIZ;
        int iHashCode = (((rectF == null ? 0 : rectF.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Integer num = this.LIZJ;
        return ((((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraStreamRenderData(contentInScreen=");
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

    public C21030917Bo(RectF rectF, boolean z, Integer num, boolean z2, Matrix gridMatrix, String seiRaw) {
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
