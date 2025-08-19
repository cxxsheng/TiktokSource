package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01I9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01I9 {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01I9) {
            return CheckNpe.checkEqual(((C01I9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CanvasInfo:%s,%s,%s", LIZ());
    }

    public C01I9(int i, int i2, float f) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
    }
}
