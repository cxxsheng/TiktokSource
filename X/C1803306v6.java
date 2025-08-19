package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.06v6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1803306v6 {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1803306v6) {
            return CheckNpe.checkEqual(((C1803306v6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RechargeDialogShowChangeEvent:%s", LIZ());
    }

    public C1803306v6() {
        this(false);
    }

    public C1803306v6(boolean z) {
        this.LIZ = z;
    }
}
