package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1749150vVe {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1749150vVe) {
            return CheckNpe.checkEqual(((C1749150vVe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AvatarAction:%s", LIZ());
    }

    public C1749150vVe() {
        this(false);
    }

    public C1749150vVe(boolean z) {
        this.LIZ = z;
    }
}
