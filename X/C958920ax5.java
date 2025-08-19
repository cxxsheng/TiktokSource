package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ax5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958920ax5 {
    public final float LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958920ax5) {
            return CheckNpe.checkEqual(((C958920ax5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AndroidFlingSpline$FlingResult:%s,%s", LIZ());
    }

    public C958920ax5(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
