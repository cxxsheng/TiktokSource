package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dMS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051530dMS {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public C1051530dMS() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1051530dMS) {
            return CheckNpe.checkEqual(((C1051530dMS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BravoInputState:%s,%s,%s", LIZ());
    }

    public C1051530dMS(int i) {
        this.LIZ = false;
        this.LIZIZ = false;
        this.LIZJ = false;
    }
}
