package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0SlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734810SlI {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final boolean LJII;

    public C734810SlI() {
        this(0.0f, 0.0f, 0.0f, 0, 0, 0, 0, false, 255);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C734810SlI) {
            return CheckNpe.checkEqual(((C734810SlI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PixelPreviewParams:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C734810SlI(float f, float f2, float f3, int i, int i2, int i3, int i4, boolean z, int i5) {
        f = (i5 & 1) != 0 ? 0.0f : f;
        f2 = (i5 & 2) != 0 ? 0.0f : f2;
        f3 = (i5 & 4) != 0 ? 1.0f : f3;
        i = (i5 & 8) != 0 ? 0 : i;
        i2 = (i5 & 16) != 0 ? 0 : i2;
        i3 = (i5 & 32) != 0 ? 0 : i3;
        i4 = (i5 & 64) != 0 ? 0 : i4;
        z = (i5 & 128) != 0 ? false : z;
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = z;
    }
}
