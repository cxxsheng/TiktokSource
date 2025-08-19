package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WHD, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WHD {
    public final float LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0WHD) {
            return CheckNpe.checkEqual(((C0WHD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GridModuleTitleConfig:%s,%s,%s", LIZ());
    }

    public C0WHD(float f, boolean z, int i) {
        this.LIZ = f;
        this.LIZIZ = z;
        this.LIZJ = i;
    }
}
