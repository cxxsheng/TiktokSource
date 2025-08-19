package X;

import android.graphics.PointF;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MZH, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZH {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final ScalingUtils.ScaleType LIZLLL;
    public final PointF LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0MZH) {
            return CheckNpe.checkEqual(((C0MZH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverSizeHelper$SizeConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C0MZH(int i, int i2, String urlSize, ScalingUtils.ScaleType scaleType, PointF focusPoint) {
        Intrinsics.checkNotNullParameter(urlSize, "urlSize");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        Intrinsics.checkNotNullParameter(focusPoint, "focusPoint");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = urlSize;
        this.LIZLLL = scaleType;
        this.LJ = focusPoint;
    }
}
