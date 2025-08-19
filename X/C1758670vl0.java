package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vl0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758670vl0 {
    public boolean LIZ = false;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758670vl0) {
            return CheckNpe.checkEqual(((C1758670vl0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileRecommendTipStatusHolder$TipStatus:%s", LIZ());
    }
}
