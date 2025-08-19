package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Ge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C346901Ge {
    public int LIZ;

    public final Object[] LIZ() {
        return new Object[]{null, Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C346901Ge) {
            return CheckNpe.checkEqual(((C346901Ge) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlotInfo:%s,%s", LIZ());
    }
}
