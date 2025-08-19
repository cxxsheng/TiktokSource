package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0R6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694660R6n {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C694660R6n) {
            return CheckNpe.checkEqual(((C694660R6n) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GoEditActivityTask$IntentBuildStatus:%s", LIZ());
    }

    public C694660R6n() {
        this(false);
    }

    public C694660R6n(boolean z) {
        this.LIZ = z;
    }
}
