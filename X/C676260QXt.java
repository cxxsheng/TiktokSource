package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676260QXt {
    public int LIZ;
    public final double LIZIZ;
    public final double LIZJ;

    public C676260QXt() {
        this(0, 0.0d, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C676260QXt) {
            return CheckNpe.checkEqual(((C676260QXt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocationConfig:%s,%s,%s", LIZ());
    }

    public C676260QXt(int i, double d, double d2) {
        this.LIZ = i;
        this.LIZIZ = d;
        this.LIZJ = d2;
    }

    public /* synthetic */ C676260QXt(int i, double d, int i2) {
        this((i2 & 1) != 0 ? 17 : i, 0.0d, (i2 & 4) != 0 ? 0.0d : d);
    }
}
