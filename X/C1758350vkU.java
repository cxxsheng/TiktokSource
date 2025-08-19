package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vkU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758350vkU implements InterfaceC19675511ri {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758350vkU) {
            return CheckNpe.checkEqual(((C1758350vkU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return false;
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomBarHeightChangeIntent:%s", LIZ());
    }

    public C1758350vkU(int i) {
        this.LIZ = i;
    }
}
