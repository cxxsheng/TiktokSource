package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959780ayT {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959780ayT) {
            return CheckNpe.checkEqual(((C959780ayT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OHRSlideSpeedFeature:%s,%s,%s", LIZ());
    }

    public C959780ayT(float f, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
