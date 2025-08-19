package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0B9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287830B9u {
    public final int LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public C287830B9u() {
        this(0, 0, false, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C287830B9u) {
            return CheckNpe.checkEqual(((C287830B9u) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomSheetConfig:%s,%s,%s,%s", LIZ());
    }

    public C287830B9u(int i, int i2, boolean z, int i3) {
        z = (i3 & 2) != 0 ? true : z;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? (int) (i * 0.73f) : i2;
        this.LIZ = 0;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
