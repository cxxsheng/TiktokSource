package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0m4V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386360m4V {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1386360m4V) {
            return CheckNpe.checkEqual(((C1386360m4V) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SaveDraftStates:%s,%s", LIZ());
    }

    public C1386360m4V(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
