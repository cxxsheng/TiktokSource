package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LYJ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LYJ {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LYJ) {
            return CheckNpe.checkEqual(((C0LYJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Location:%s,%s", LIZ());
    }

    public C0LYJ(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
