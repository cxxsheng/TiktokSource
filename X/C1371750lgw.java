package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0lgw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371750lgw extends AbstractC1371810lh2 {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1371750lgw) {
            return CheckNpe.checkEqual(((C1371750lgw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowState$Empty:%s", LIZ());
    }

    public C1371750lgw(boolean z) {
        this.LIZ = z;
    }
}
