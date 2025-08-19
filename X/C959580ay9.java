package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ay9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959580ay9 {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959580ay9) {
            return CheckNpe.checkEqual(((C959580ay9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnnounceGlobalSettingUiState:%s", LIZ());
    }

    public C959580ay9() {
        this(false);
    }

    public C959580ay9(boolean z) {
        this.LIZ = z;
    }
}
