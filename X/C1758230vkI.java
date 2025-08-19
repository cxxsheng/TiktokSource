package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758230vkI {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758230vkI) {
            return CheckNpe.checkEqual(((C1758230vkI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchState:%s", LIZ());
    }

    public C1758230vkI() {
        this(0);
    }

    public C1758230vkI(int i) {
        this.LIZ = i;
    }
}
