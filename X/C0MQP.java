package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0MQP, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MQP {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0MQP) {
            return CheckNpe.checkEqual(((C0MQP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PickerSectionHeaderConfig:%s", LIZ());
    }

    public C0MQP() {
        this(false);
    }

    public C0MQP(boolean z) {
        this.LIZ = z;
    }
}
