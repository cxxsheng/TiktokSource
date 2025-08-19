package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0CdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322320CdX {
    public boolean LIZ;

    public C322320CdX() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C322320CdX) {
            return CheckNpe.checkEqual(((C322320CdX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PathParams:%s", LIZ());
    }

    public C322320CdX(int i) {
        this.LIZ = false;
    }
}
