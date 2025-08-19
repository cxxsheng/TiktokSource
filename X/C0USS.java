package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USS, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USS {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USS) {
            return CheckNpe.checkEqual(((C0USS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMChatShareDialogEvent:%s", LIZ());
    }

    public C0USS(boolean z) {
        this.LIZ = z;
    }
}
