package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961270b0s {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961270b0s) {
            return CheckNpe.checkEqual(((C961270b0s) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LinkTypeParams:%s,%s", LIZ());
    }

    public C961270b0s(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
