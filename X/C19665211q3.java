package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11q3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19665211q3 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C19665211q3() {
        this(false, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19665211q3) {
            return CheckNpe.checkEqual(((C19665211q3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameMultiTabUIStyle:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C19665211q3(boolean z, boolean z2, int i, int i2) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? 0 : i, 0, false);
    }

    public C19665211q3(boolean z, boolean z2, int i, int i2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z3;
    }
}
