package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20977616wF {
    public final List<C20971516vG> LIZ;
    public final RectF LIZIZ;
    public final RectF LIZJ;
    public final Matrix LIZLLL;
    public final AbstractC284170AyC LJ;
    public final C20954916sa LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20977616wF)) {
            return false;
        }
        C20977616wF c20977616wF = (C20977616wF) obj;
        return Intrinsics.areEqual(this.LIZ, c20977616wF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20977616wF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20977616wF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20977616wF.LIZLLL) && Intrinsics.areEqual(this.LJ, c20977616wF.LJ) && Intrinsics.areEqual(this.LJFF, c20977616wF.LJFF);
    }

    public final int hashCode() {
        List<C20971516vG> list = this.LIZ;
        int iHashCode = (((((((((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        C20954916sa c20954916sa = this.LJFF;
        return iHashCode + (c20954916sa != null ? c20954916sa.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutStatus(status=");
        sb.append(this.LIZ);
        sb.append(", visibleArea=");
        sb.append(this.LIZIZ);
        sb.append(", micVisibleArea=");
        sb.append(this.LIZJ);
        sb.append(", gridMatrix=");
        sb.append(this.LIZLLL);
        sb.append(", uiLayoutIndex=");
        sb.append(this.LJ);
        sb.append(", containerMargin=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C20977616wF(List list, RectF rectF, RectF rectF2, Matrix matrix, AbstractC284170AyC abstractC284170AyC) {
        this(list, rectF, rectF2, matrix, abstractC284170AyC, null);
    }

    public C20977616wF(List<C20971516vG> list, RectF visibleArea, RectF micVisibleArea, Matrix gridMatrix, AbstractC284170AyC uiLayoutIndex, C20954916sa c20954916sa) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        Intrinsics.checkNotNullParameter(micVisibleArea, "micVisibleArea");
        Intrinsics.checkNotNullParameter(gridMatrix, "gridMatrix");
        Intrinsics.checkNotNullParameter(uiLayoutIndex, "uiLayoutIndex");
        this.LIZ = list;
        this.LIZIZ = visibleArea;
        this.LIZJ = micVisibleArea;
        this.LIZLLL = gridMatrix;
        this.LJ = uiLayoutIndex;
        this.LJFF = c20954916sa;
    }
}
