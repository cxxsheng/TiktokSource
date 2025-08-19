package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074630dxi {
    public final String LIZ = "#FFFFFF";
    public final String LIZIZ = "#57161823";
    public final float LIZJ = 0.5f;
    public final float LIZLLL = 10.5f;
    public final String LJ = "line";

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1074630dxi) {
            return CheckNpe.checkEqual(((C1074630dxi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Delimiter2:%s,%s,%s,%s,%s", LIZ());
    }
}
