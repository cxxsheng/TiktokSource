package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0lY0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366210lY0 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final float LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Float.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1366210lY0) {
            return CheckNpe.checkEqual(((C1366210lY0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChapterSeekBarMapper$ProgressChapter:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1366210lY0(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        float f;
        if (i5 > 0) {
            i7 = i2 - (i5 - i3);
        } else {
            i7 = i2;
        }
        i7 = i6 > 0 ? i7 - (i4 - i6) : i7;
        if (i7 > 0) {
            f = i2 / i7;
        } else {
            f = 1.0f;
        }
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = f;
    }
}
