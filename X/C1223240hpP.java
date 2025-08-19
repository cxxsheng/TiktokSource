package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0hpP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223240hpP {
    public static volatile Boolean LIZJ;
    public boolean LIZ;
    public boolean LIZIZ;

    public C1223240hpP() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1223240hpP) {
            return CheckNpe.checkEqual(((C1223240hpP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnvInfo:%s,%s", LIZ());
    }

    public C1223240hpP(int i) {
        this.LIZ = true;
        this.LIZIZ = false;
    }
}
