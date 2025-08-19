package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rsf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609660rsf {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ = 0;
    public final int LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1609660rsf) {
            return CheckNpe.checkEqual(((C1609660rsf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollBarrageController$DanmakuConfig:%s,%s,%s,%s", LIZ());
    }

    public C1609660rsf(int i, int i2, int i3) {
        this.LIZIZ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LIZ = i2 / i;
    }
}
