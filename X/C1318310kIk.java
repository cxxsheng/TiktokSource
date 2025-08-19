package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318310kIk {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final double LIZLLL;
    public final double LJ;
    public final double LJFF;
    public final double LJI;
    public final double LJII;
    public final long LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Double.valueOf(this.LIZLLL), Double.valueOf(this.LJ), Double.valueOf(this.LJFF), Double.valueOf(this.LJI), Double.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1318310kIk) {
            return CheckNpe.checkEqual(((C1318310kIk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AntiAddictionThresholdRule:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1318310kIk(int i, int i2, String tag, double d, double d2, double d3, double d4, double d5, long j) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = tag;
        this.LIZLLL = d;
        this.LJ = d2;
        this.LJFF = d3;
        this.LJI = d4;
        this.LJII = d5;
        this.LJIIIIZZ = j;
    }
}
