package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17C7, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17C7 {
    public final RectF LIZ;
    public final RectF LIZIZ;
    public final Matrix LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17C7) {
            return CheckNpe.checkEqual(((C17C7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LayoutResult:%s,%s,%s", LIZ());
    }

    public C17C7(Matrix gridMatrix, RectF visibleArea, RectF playerArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        Intrinsics.checkNotNullParameter(playerArea, "playerArea");
        Intrinsics.checkNotNullParameter(gridMatrix, "gridMatrix");
        this.LIZ = visibleArea;
        this.LIZIZ = playerArea;
        this.LIZJ = gridMatrix;
    }
}
