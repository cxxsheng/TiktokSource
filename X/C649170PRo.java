package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0PRo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649170PRo {
    public final boolean LIZ = true;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C649170PRo) {
            return CheckNpe.checkEqual(((C649170PRo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowOrHideAdjustDialogEvent:%s", LIZ());
    }
}
