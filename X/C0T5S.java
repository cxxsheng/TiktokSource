package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0T5S, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T5S {
    public final float LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;

    public C0T5S() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T5S) {
            return CheckNpe.checkEqual(((C0T5S) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VEPreviewPerformanceInfo:%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C0T5S(int i) {
        this(-1.0f, -1.0f, -1, -1);
    }

    public C0T5S(float f, float f2, int i, int i2) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f2;
    }

    public static C0T5S LIZ(C0T5S c0t5s, float f, int i, int i2, float f2, int i3) {
        if ((i3 & 1) != 0) {
            f = c0t5s.LIZ;
        }
        if ((i3 & 2) != 0) {
            i = c0t5s.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            i2 = c0t5s.LIZJ;
        }
        if ((i3 & 8) != 0) {
            f2 = c0t5s.LIZLLL;
        }
        return new C0T5S(f, f2, i, i2);
    }
}
