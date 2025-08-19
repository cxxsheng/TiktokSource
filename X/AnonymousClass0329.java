package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0329, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0329 {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0329) {
            return CheckNpe.checkEqual(((AnonymousClass0329) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxDataCenter:%s,%s", LIZ());
    }

    public AnonymousClass0329() {
        this(-1, -1);
    }

    public AnonymousClass0329(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
