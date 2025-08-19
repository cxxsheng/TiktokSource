package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0R9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695360R9f {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C695360R9f) {
            return CheckNpe.checkEqual(((C695360R9f) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MaskViewData:%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C695360R9f(int i, int i2, float f) {
        this(i, i2, f, 0, 0);
    }

    public static C695360R9f LIZ(C695360R9f c695360R9f, int i, int i2, int i3) {
        int i4;
        float f;
        int i5 = i2;
        int i6 = i;
        int i7 = 0;
        if ((i3 & 1) != 0) {
            i4 = c695360R9f.LIZ;
        } else {
            i4 = 0;
        }
        if ((i3 & 2) != 0) {
            i7 = c695360R9f.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            f = c695360R9f.LIZJ;
        } else {
            f = 0.0f;
        }
        if ((i3 & 8) != 0) {
            i6 = c695360R9f.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            i5 = c695360R9f.LJ;
        }
        c695360R9f.getClass();
        return new C695360R9f(i4, i7, f, i6, i5);
    }

    public C695360R9f(int i, int i2, float f, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
