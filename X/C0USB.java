package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USB, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USB {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USB) {
            return CheckNpe.checkEqual(((C0USB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserActiveStatusChangeEvent:%s", LIZ());
    }

    public C0USB() {
        this(false);
    }

    public C0USB(boolean z) {
        this.LIZ = z;
    }
}
