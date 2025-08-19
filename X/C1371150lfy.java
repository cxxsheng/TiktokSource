package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0lfy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371150lfy implements InterfaceC1371260lg9 {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1371150lfy) {
            return CheckNpe.checkEqual(((C1371150lfy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextColor:%s", LIZ());
    }

    public C1371150lfy(int i) {
        this.LIZ = i;
    }
}
