package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ef8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374270Ef8 {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C374270Ef8) {
            return CheckNpe.checkEqual(((C374270Ef8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabUIState:%s", LIZ());
    }

    public C374270Ef8(boolean z) {
        this.LIZ = z;
    }
}
