package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20977716wG {
    public final Matrix LIZ;
    public final RectF LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final C0URY LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20977716wG)) {
            return false;
        }
        C20977716wG c20977716wG = (C20977716wG) obj;
        return Intrinsics.areEqual(this.LIZ, c20977716wG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20977716wG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20977716wG.LIZJ) && this.LIZLLL == c20977716wG.LIZLLL && Intrinsics.areEqual(this.LJ, c20977716wG.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        C0URY c0ury = this.LJ;
        return iHashCode + (c0ury == null ? 0 : c0ury.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractStatus(gridMatrix=");
        sb.append(this.LIZ);
        sb.append(", visibleArea=");
        sb.append(this.LIZIZ);
        sb.append(", seiRaw=");
        sb.append(this.LIZJ);
        sb.append(", uiLayoutIndex=");
        sb.append(this.LIZLLL);
        sb.append(", businessData=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20977716wG(Matrix gridMatrix, RectF visibleArea, String seiRaw, int i) {
        Intrinsics.checkNotNullParameter(gridMatrix, "gridMatrix");
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        Intrinsics.checkNotNullParameter(seiRaw, "seiRaw");
        this.LIZ = gridMatrix;
        this.LIZIZ = visibleArea;
        this.LIZJ = seiRaw;
        this.LIZLLL = i;
        this.LJ = null;
    }
}
