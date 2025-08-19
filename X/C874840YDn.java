package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0YDn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874840YDn {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C874840YDn) {
            return CheckNpe.checkEqual(((C874840YDn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveSize:%s,%s", LIZ());
    }

    public C874840YDn() {
        this(0, 0);
    }

    public C874840YDn(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
