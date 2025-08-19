package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Htf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459720Htf {
    public double LIZ;
    public int LIZIZ;
    public int LIZJ;

    public C459720Htf() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C459720Htf) {
            return CheckNpe.checkEqual(((C459720Htf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AVBatteryInfo:%s,%s,%s", LIZ());
    }

    public C459720Htf(int i) {
        this.LIZ = 0.0d;
        this.LIZIZ = -1;
        this.LIZJ = 1;
    }
}
