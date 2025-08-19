package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0D5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337700D5p {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C337700D5p) {
            return CheckNpe.checkEqual(((C337700D5p) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InflowFullAddProductCount:%s", LIZ());
    }

    public C337700D5p(int i) {
        this.LIZ = i;
    }
}
