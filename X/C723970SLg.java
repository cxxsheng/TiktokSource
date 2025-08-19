package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0SLg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723970SLg {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C723970SLg) {
            return CheckNpe.checkEqual(((C723970SLg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonClosePanelEvent:%s", LIZ());
    }

    public C723970SLg(boolean z) {
        this.LIZ = z;
    }
}
