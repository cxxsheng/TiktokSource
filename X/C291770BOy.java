package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0BOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291770BOy {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C291770BOy) {
            return CheckNpe.checkEqual(((C291770BOy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JumpToOtherRoomCloseDialogEvent:%s", LIZ());
    }

    public C291770BOy() {
        this(false);
    }

    public C291770BOy(boolean z) {
        this.LIZ = z;
    }
}
