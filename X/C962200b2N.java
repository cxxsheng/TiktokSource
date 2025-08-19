package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962200b2N {
    public final int LIZ;
    public final boolean LIZIZ;
    public final float LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public C962200b2N() {
        this(false, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962200b2N) {
            return CheckNpe.checkEqual(((C962200b2N) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKBeautyItemViewConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C962200b2N(boolean z, int i) {
        int i2;
        float f;
        boolean z2;
        if ((i & 1) != 0) {
            i2 = -65536;
        } else {
            i2 = 0;
        }
        z = (i & 2) != 0 ? false : z;
        if ((i & 4) != 0) {
            f = 8.0f;
        } else {
            f = 0.0f;
        }
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z3 = (i & 16) != 0;
        this.LIZ = i2;
        this.LIZIZ = z;
        this.LIZJ = f;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
