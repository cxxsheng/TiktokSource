package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C348001Gp {
    public final int LIZ;

    public C348001Gp() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C348001Gp) {
            return CheckNpe.checkEqual(((C348001Gp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonAPISuccess:%s", LIZ());
    }

    public C348001Gp(int i) {
        this.LIZ = 0;
    }
}
