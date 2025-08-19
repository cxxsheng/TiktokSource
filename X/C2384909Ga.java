package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.09Ga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2384909Ga {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2384909Ga) {
            return CheckNpe.checkEqual(((C2384909Ga) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TheaterTabPostAutoPlay:%s,%s", LIZ());
    }

    public C2384909Ga() {
        this(false, false);
    }

    public C2384909Ga(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
