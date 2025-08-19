package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711870RpO {
    public final long LIZIZ;
    public final long LIZLLL;
    public final float LJ;
    public final long LIZ = 0;
    public final long LIZJ = 0;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C711870RpO) {
            return CheckNpe.checkEqual(((C711870RpO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimelineParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C711870RpO(float f, long j, long j2) {
        this.LIZIZ = j;
        this.LIZLLL = j2;
        this.LJ = f;
    }
}
