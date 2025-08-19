package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0lXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366130lXs {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final float LJII;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Float.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1366130lXs) {
            return CheckNpe.checkEqual(((C1366130lXs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HighlightSeekBarMapper$ProgressHighlightBetweenArea:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1366130lXs(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        float f;
        if (i6 > 0) {
            i8 = i2 - (i6 - i3);
        } else {
            i8 = i2;
        }
        i8 = i7 > 0 ? i8 - (i5 - i7) : i8;
        if (i8 > 0) {
            f = i2 / i8;
        } else {
            f = 1.0f;
        }
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = f;
    }
}
