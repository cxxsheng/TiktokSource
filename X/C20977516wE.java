package X;

import android.graphics.Matrix;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20977516wE {
    public final Map<String, C20977916wI> LIZ;
    public final List<C20977916wI> LIZIZ;
    public final C20977916wI LIZJ;
    public final C20993616yp LIZLLL;
    public final int LJ;
    public final AbstractC20975316vs LJFF;
    public final Matrix LJI;
    public final C20954916sa LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20977516wE)) {
            return false;
        }
        C20977516wE c20977516wE = (C20977516wE) obj;
        return Intrinsics.areEqual(this.LIZ, c20977516wE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20977516wE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20977516wE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20977516wE.LIZLLL) && this.LJ == c20977516wE.LJ && Intrinsics.areEqual(this.LJFF, c20977516wE.LJFF) && Intrinsics.areEqual(this.LJI, c20977516wE.LJI) && Intrinsics.areEqual(this.LJII, c20977516wE.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C20977916wI c20977916wI = this.LIZJ;
        int iHashCode2 = (((((((((iHashCode + (c20977916wI == null ? 0 : c20977916wI.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        C20954916sa c20954916sa = this.LJII;
        return iHashCode2 + (c20954916sa != null ? c20954916sa.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutFrame(layoutConfigFrames=");
        sb.append(this.LIZ);
        sb.append(", audienceConfigFrames=");
        sb.append(this.LIZIZ);
        sb.append(", gameConfigFrame=");
        sb.append(this.LIZJ);
        sb.append(", canvasTransform=");
        sb.append(this.LIZLLL);
        sb.append(", count=");
        sb.append(this.LJ);
        sb.append(", uiLayout=");
        sb.append(this.LJFF);
        sb.append(", gridMatrix=");
        sb.append(this.LJI);
        sb.append(", containerMargin=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20977516wE(Map<String, C20977916wI> layoutConfigFrames, List<C20977916wI> audienceConfigFrames, C20977916wI c20977916wI, C20993616yp canvasTransform, int i, AbstractC20975316vs uiLayout, Matrix gridMatrix, C20954916sa c20954916sa) {
        Intrinsics.checkNotNullParameter(layoutConfigFrames, "layoutConfigFrames");
        Intrinsics.checkNotNullParameter(audienceConfigFrames, "audienceConfigFrames");
        Intrinsics.checkNotNullParameter(canvasTransform, "canvasTransform");
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        Intrinsics.checkNotNullParameter(gridMatrix, "gridMatrix");
        this.LIZ = layoutConfigFrames;
        this.LIZIZ = audienceConfigFrames;
        this.LIZJ = c20977916wI;
        this.LIZLLL = canvasTransform;
        this.LJ = i;
        this.LJFF = uiLayout;
        this.LJI = gridMatrix;
        this.LJII = c20954916sa;
    }
}
