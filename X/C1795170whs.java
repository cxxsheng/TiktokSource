package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0whs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795170whs {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final float LIZJ;
    public final double LIZLLL;
    public final double LJ;
    public final double LJFF;
    public final double LJI;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL), Double.valueOf(this.LJ), Double.valueOf(this.LJFF), Double.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1795170whs) {
            return CheckNpe.checkEqual(((C1795170whs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StreamAudioState:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1795170whs(boolean z, boolean z2, float f, double d, double d2, double d3, double d4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = f;
        this.LIZLLL = d;
        this.LJ = d2;
        this.LJFF = d3;
        this.LJI = d4;
    }
}
