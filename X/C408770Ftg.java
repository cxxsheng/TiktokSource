package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ftg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408770Ftg {
    public final float LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C408770Ftg) {
            return CheckNpe.checkEqual(((C408770Ftg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SizeData:%s,%s", LIZ());
    }

    public C408770Ftg(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
