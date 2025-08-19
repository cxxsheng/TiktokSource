package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.079l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18582079l {
    public final boolean LIZ = false;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18582079l) {
            return CheckNpe.checkEqual(((C18582079l) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowBubbleEvent:%s", LIZ());
    }
}
