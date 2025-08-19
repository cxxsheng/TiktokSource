package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713870uak extends C1713660uaP {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1713870uak) {
            return CheckNpe.checkEqual(((C1713870uak) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FullRefreshStartData:%s", LIZ());
    }

    public C1713870uak() {
        this(0);
    }

    public C1713870uak(int i) {
        this.LIZ = i;
    }
}
