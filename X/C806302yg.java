package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02yg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C806302yg {
    public final int LIZ = 15;
    public final int LIZIZ = 23;
    public final int LIZJ = 14;
    public final float LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C806302yg) {
            return CheckNpe.checkEqual(((C806302yg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomBarUI:%s,%s,%s,%s", LIZ());
    }

    public C806302yg(float f) {
        this.LIZLLL = f;
    }
}
