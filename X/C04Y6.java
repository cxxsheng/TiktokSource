package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.04Y6, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04Y6 {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C04Y6) {
            return CheckNpe.checkEqual(((C04Y6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImmersiveStatusBarManager$StatusBarConfig:%s,%s", LIZ());
    }

    public C04Y6(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
