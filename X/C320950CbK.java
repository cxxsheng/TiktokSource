package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0CbK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320950CbK {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public C320950CbK() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C320950CbK) {
            return CheckNpe.checkEqual(((C320950CbK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ControlParams:%s,%s,%s", LIZ());
    }

    public C320950CbK(int i) {
        this.LIZ = false;
        this.LIZIZ = false;
        this.LIZJ = false;
    }
}
