package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959200axX {
    public final double LIZ;
    public final double LIZIZ;
    public final long LIZJ;
    public final float LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959200axX) {
            return CheckNpe.checkEqual(((C959200axX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IXPlayApiForLive$CGLocation:%s,%s,%s,%s", LIZ());
    }

    public C959200axX() {
        this(0.0d, 0.0d, 0L, 0.0f);
    }

    public C959200axX(double d, double d2, long j, float f) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = j;
        this.LIZLLL = f;
    }
}
