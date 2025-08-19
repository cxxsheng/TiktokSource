package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b5X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964160b5X {
    public final float LIZ;
    public final float LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C964160b5X) {
            return CheckNpe.checkEqual(((C964160b5X) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmartTaskVolumeAdjustmentServiceImpl$StrategyResult:%s,%s,%s", LIZ());
    }

    public C964160b5X(float f, float f2, boolean z) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = z;
    }
}
