package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rhn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602920rhn {
    public final String LIZ;
    public final int LIZIZ;
    public final double LIZJ;
    public final double LIZLLL;
    public final double LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL), Double.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1602920rhn) {
            return CheckNpe.checkEqual(((C1602920rhn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WSPayloadDecompressInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1602920rhn(String name, int i, double d, double d2, double d3, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = i;
        this.LIZJ = d;
        this.LIZLLL = d2;
        this.LJ = d3;
        this.LJFF = i2;
    }
}
