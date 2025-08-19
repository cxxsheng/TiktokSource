package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ftd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408740Ftd {
    public final float LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C408740Ftd) {
            return CheckNpe.checkEqual(((C408740Ftd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BrightInfo:%s,%s,%s", LIZ());
    }

    public C408740Ftd() {
        this(-1.0f, -1, -1);
    }

    public C408740Ftd(float f, int i, int i2) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
