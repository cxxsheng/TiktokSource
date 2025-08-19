package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0nlX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451480nlX {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1451480nlX) {
            return CheckNpe.checkEqual(((C1451480nlX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameLiveError:%s,%s", LIZ());
    }

    public C1451480nlX(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
