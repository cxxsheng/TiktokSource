package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Iy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C354101Iy {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C354101Iy) {
            return CheckNpe.checkEqual(((C354101Iy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxBridgeOptConfig:%s", LIZ());
    }

    public C354101Iy() {
        this(true);
    }

    public C354101Iy(boolean z) {
        this.LIZ = z;
    }
}
