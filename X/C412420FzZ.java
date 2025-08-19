package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FzZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412420FzZ {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final float LJI = 0.0f;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Float.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C412420FzZ) {
            return CheckNpe.checkEqual(((C412420FzZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedDimens:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C412420FzZ(int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        int i7 = i5 / 2;
        int i8 = i6 / 2;
        RangesKt___RangesKt.coerceAtLeast(i - i7, 0);
        RangesKt___RangesKt.coerceAtLeast(i2 - i7, 0);
        RangesKt___RangesKt.coerceAtLeast(i3 - i8, 0);
        RangesKt___RangesKt.coerceAtLeast(i4 - i8, 0);
    }
}
