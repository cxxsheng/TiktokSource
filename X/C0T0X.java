package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0T0X, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T0X {
    public final boolean LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C0T0X() {
        this(0, (boolean) (0 == true ? 1 : 0), 0.0f, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T0X) {
            return CheckNpe.checkEqual(((C0T0X) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EffectTextScaleInfo:%s,%s,%s,%s", LIZ());
    }

    public final float LIZIZ() {
        float f = this.LIZIZ;
        if (f == 0.0f) {
            return 1.0f;
        }
        return 1 / f;
    }

    public C0T0X(float f, boolean z, int i, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = i;
        this.LIZLLL = z2;
    }

    public /* synthetic */ C0T0X(int i, boolean z, float f, int i2) {
        this((i2 & 2) != 0 ? 1.0f : f, (i2 & 1) != 0 ? true : z, (i2 & 4) != 0 ? -1 : i, false);
    }
}
