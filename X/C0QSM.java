package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QSM, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QSM {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0QSM) {
            return CheckNpe.checkEqual(((C0QSM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RefreshCover:%s", LIZ());
    }

    public C0QSM() {
        this(false);
    }

    public C0QSM(boolean z) {
        this.LIZ = z;
    }
}
