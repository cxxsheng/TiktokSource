package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0SCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721670SCk {
    public final int LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public C721670SCk() {
        this(0, 0, 0, 0, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C721670SCk) {
            return CheckNpe.checkEqual(((C721670SCk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageSizeInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C721670SCk(int i, int i2, int i3, int i4, int i5) {
        i = (i5 & 1) != 0 ? 0 : i;
        i2 = (i5 & 2) != 0 ? 0 : i2;
        i3 = (i5 & 16) != 0 ? 0 : i3;
        i4 = (i5 & 32) != 0 ? 0 : i4;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = i3;
        this.LJFF = i4;
    }
}
