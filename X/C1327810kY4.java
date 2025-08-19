package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0kY4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327810kY4 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL = 0;
    public final int LJ;
    public final int LJFF;
    public final float LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Float.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1327810kY4) {
            return CheckNpe.checkEqual(((C1327810kY4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedDimens:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1327810kY4(int i, int i2, int i3, int i4, int i5, float f) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = f;
        int i6 = i4 / 2;
        this.LJII = i6;
        this.LJIIIIZZ = i5 / 2;
        this.LJIIIZ = RangesKt___RangesKt.coerceAtLeast(i - i6, 0);
        this.LJIIJ = RangesKt___RangesKt.coerceAtLeast(i2 - this.LJII, 0);
        this.LJIIJJI = RangesKt___RangesKt.coerceAtLeast(i3 - this.LJIIIIZZ, 0);
        this.LJIIL = RangesKt___RangesKt.coerceAtLeast(-this.LJIIIIZZ, 0);
        this.LJIILIIL = i + i4 + i2;
    }
}
