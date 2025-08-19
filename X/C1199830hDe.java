package X;

import android.graphics.PointF;
import android.graphics.RectF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199830hDe {
    public final int LIZ;
    public RectF LIZIZ;
    public PointF LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final RectF LJFF;
    public final boolean LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), this.LJFF, Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1199830hDe) {
            return CheckNpe.checkEqual(((C1199830hDe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CirclePoint:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1199830hDe(int i, RectF rect, boolean z, boolean z2, int i2) {
        PointF centralPoint;
        i = (i2 & 1) != 0 ? 0 : i;
        if ((i2 & 4) != 0) {
            float f = 2;
            centralPoint = new PointF(rect.left + (rect.width() / f), rect.top + (rect.height() / f));
        } else {
            centralPoint = null;
        }
        z = (i2 & 8) != 0 ? true : z;
        RectF clickRectF = (i2 & 32) != 0 ? new RectF() : null;
        z2 = (i2 & 64) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(centralPoint, "centralPoint");
        Intrinsics.checkNotNullParameter(clickRectF, "clickRectF");
        this.LIZ = i;
        this.LIZIZ = rect;
        this.LIZJ = centralPoint;
        this.LIZLLL = z;
        this.LJ = false;
        this.LJFF = clickRectF;
        this.LJI = z2;
    }
}
