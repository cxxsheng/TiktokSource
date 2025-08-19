package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vlY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759010vlY {
    public final int LIZ = -1;
    public final boolean LIZIZ = true;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1759010vlY) {
            return CheckNpe.checkEqual(((C1759010vlY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ISeiWriter$FieldAttributes:%s,%s", LIZ());
    }
}
