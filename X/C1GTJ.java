package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1GTJ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GTJ {
    public final float LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1GTJ) {
            return CheckNpe.checkEqual(((C1GTJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WhitePoint:%s,%s", LIZ());
    }

    public final float[] LIZIZ() {
        float f = this.LIZ;
        float f2 = this.LIZIZ;
        return new float[]{f / f2, 1.0f, ((1.0f - f) - f2) / f2};
    }

    public C1GTJ(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
