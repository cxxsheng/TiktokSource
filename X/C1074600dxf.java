package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074600dxf {
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;
    public final String LIZ = "#ffff00";
    public final String LIZIZ = "#ffff00";
    public final float LIZJ = 0.0f;
    public final float LJIIIIZZ = 0.0f;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1074600dxf) {
            return CheckNpe.checkEqual(((C1074600dxf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContainerView:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1074600dxf(float f, float f2, float f3, float f4, float f5) {
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = f3;
        this.LJI = f4;
        this.LJII = f5;
    }
}
