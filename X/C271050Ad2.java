package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ad2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271050Ad2 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public C271050Ad2() {
        this(false, false, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C271050Ad2) {
            return CheckNpe.checkEqual(((C271050Ad2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvMusicDownloadConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C271050Ad2(boolean z, boolean z2, int i) {
        boolean z3;
        boolean z4;
        if ((i & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z = (i & 2) != 0 ? true : z;
        z2 = (i & 4) != 0 ? true : z2;
        if ((i & 8) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean z5 = (i & 16) != 0;
        this.LIZ = z3;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z4;
        this.LJ = z5;
    }
}
