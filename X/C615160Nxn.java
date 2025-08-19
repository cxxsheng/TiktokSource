package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Nxn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615160Nxn {
    public static final C615160Nxn LJ = new C615160Nxn(0.0f, 0.0f, 0.0f, 0.0f);
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C615160Nxn) {
            return CheckNpe.checkEqual(((C615160Nxn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindowUIConfig$CornerRadius:%s,%s,%s,%s", LIZ());
    }

    public final float[] LIZIZ() {
        float f = this.LIZ;
        float f2 = this.LIZIZ;
        float f3 = this.LIZJ;
        float f4 = this.LIZLLL;
        return new float[]{f, f, f2, f2, f3, f3, f4, f4};
    }

    public C615160Nxn(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
