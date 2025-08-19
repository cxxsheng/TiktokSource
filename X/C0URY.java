package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0URY, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0URY {
    public final float LIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0URY) {
            return CheckNpe.checkEqual(((C0URY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PkBusinessData:%s", LIZ());
    }

    public C0URY(float f) {
        this.LIZ = f;
    }
}
