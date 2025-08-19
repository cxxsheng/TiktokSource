package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Cia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242171Cia {
    public double LIZ;
    public double LIZIZ;
    public double LIZJ;
    public double LIZLLL;

    public C2242171Cia() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2242171Cia) {
            return CheckNpe.checkEqual(((C2242171Cia) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaddingConfig:%s,%s,%s,%s", LIZ());
    }

    public C2242171Cia(int i) {
        this.LIZ = 0.0d;
        this.LIZIZ = 0.0d;
        this.LIZJ = 0.0d;
        this.LIZLLL = 0.0d;
    }
}
