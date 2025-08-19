package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02u7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C778002u7 {
    public final boolean LIZ = false;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C778002u7) {
            return CheckNpe.checkEqual(((C778002u7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiWebViewModuleConfig:%s", LIZ());
    }
}
