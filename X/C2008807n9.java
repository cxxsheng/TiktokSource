package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07n9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2008807n9 {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2008807n9) {
            return CheckNpe.checkEqual(((C2008807n9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletTabEvent:%s", LIZ());
    }

    public C2008807n9(int i) {
        this.LIZ = i;
    }
}
