package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0328, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0328 {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0328) {
            return CheckNpe.checkEqual(((AnonymousClass0328) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxDataCenter:%s,%s", LIZ());
    }

    public AnonymousClass0328() {
        this(-1, -1);
    }

    public AnonymousClass0328(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
