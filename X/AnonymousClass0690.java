package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0690, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0690 {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0690) {
            return CheckNpe.checkEqual(((AnonymousClass0690) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewMergeConfig:%s,%s", LIZ());
    }

    public AnonymousClass0690(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
