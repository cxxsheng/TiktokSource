package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C802002xz {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C802002xz) {
            return CheckNpe.checkEqual(((C802002xz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchSceneSourceMapKey:%s,%s", LIZ());
    }

    public C802002xz() {
        this(0, 0);
    }

    public C802002xz(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
