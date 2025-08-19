package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ChD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324600ChD {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C324600ChD) {
            return CheckNpe.checkEqual(((C324600ChD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollInfo:%s,%s", LIZ());
    }

    public C324600ChD(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
