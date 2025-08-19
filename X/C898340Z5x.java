package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Z5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898340Z5x {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C898340Z5x) {
            return CheckNpe.checkEqual(((C898340Z5x) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadmoreInfo:%s,%s", LIZ());
    }

    public C898340Z5x(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
