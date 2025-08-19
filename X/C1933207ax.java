package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1933207ax extends AbstractC1128204Mr {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1933207ax) {
            return CheckNpe.checkEqual(((C1933207ax) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IconGrayCommand:%s", LIZ());
    }

    public C1933207ax(boolean z) {
        this.LIZ = z;
    }
}
