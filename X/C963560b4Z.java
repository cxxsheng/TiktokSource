package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b4Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963560b4Z {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C963560b4Z) {
            return CheckNpe.checkEqual(((C963560b4Z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SkylightViewModel$SkylightModeChangeEvent:%s,%s", LIZ());
    }

    public C963560b4Z(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
