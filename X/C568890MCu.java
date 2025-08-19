package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0MCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568890MCu {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C568890MCu) {
            return CheckNpe.checkEqual(((C568890MCu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RefPanelStatus:%s,%s", LIZ());
    }

    public C568890MCu(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
