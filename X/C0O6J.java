package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0O6J, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O6J {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0O6J) {
            return CheckNpe.checkEqual(((C0O6J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowNavBtnMaskEvent:%s", LIZ());
    }

    public C0O6J() {
        this(true);
    }

    public C0O6J(boolean z) {
        this.LIZ = z;
    }
}
