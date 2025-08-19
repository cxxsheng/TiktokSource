package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Mtl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587180Mtl {
    public final int LIZ;
    public final boolean LIZIZ;

    public C587180Mtl() {
        this(0, false, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C587180Mtl) {
            return CheckNpe.checkEqual(((C587180Mtl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GulReqByPitayaData:%s,%s", LIZ());
    }

    public C587180Mtl(int i, boolean z, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        z = (i2 & 2) != 0 ? false : z;
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
