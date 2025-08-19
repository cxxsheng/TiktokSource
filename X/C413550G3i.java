package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0G3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413550G3i {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C413550G3i) {
            return CheckNpe.checkEqual(((C413550G3i) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EpProviderCursorData:%s,%s", LIZ());
    }

    public C413550G3i(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
