package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758870vlK {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758870vlK) {
            return CheckNpe.checkEqual(((C1758870vlK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TempoImageOptions:%s,%s", LIZ());
    }

    public C1758870vlK() {
        this(false, 0);
    }

    public C1758870vlK(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
