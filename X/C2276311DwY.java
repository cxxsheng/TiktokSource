package X;

import android.view.ViewGroup;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2276311DwY {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final ViewGroup.LayoutParams LJI;
    public final ViewGroup.LayoutParams LJII;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2276311DwY) {
            return CheckNpe.checkEqual(((C2276311DwY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SurfaceViewRecord:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2276311DwY() {
        this(0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, new ViewGroup.LayoutParams(-1, -1), new ViewGroup.LayoutParams(-1, -1));
    }

    public C2276311DwY(float f, float f2, float f3, float f4, float f5, float f6, ViewGroup.LayoutParams surfaceViewParams, ViewGroup.LayoutParams containerViewParams) {
        Intrinsics.checkNotNullParameter(surfaceViewParams, "surfaceViewParams");
        Intrinsics.checkNotNullParameter(containerViewParams, "containerViewParams");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = f6;
        this.LJI = surfaceViewParams;
        this.LJII = containerViewParams;
    }
}
