package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b28, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962050b28 {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962050b28) {
            return CheckNpe.checkEqual(((C962050b28) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLFragmentConfig:%s", LIZ());
    }

    public C962050b28(boolean z) {
        this.LIZ = z;
    }
}
