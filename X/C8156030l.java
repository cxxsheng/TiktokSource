package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.030l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8156030l {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8156030l) {
            return CheckNpe.checkEqual(((C8156030l) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransitionDialogOpenEvent:%s", LIZ());
    }

    public C8156030l() {
        this(true);
    }

    public C8156030l(boolean z) {
        this.LIZ = z;
    }
}
