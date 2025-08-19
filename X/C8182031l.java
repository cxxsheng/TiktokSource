package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.031l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8182031l {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final long LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8182031l) {
            return CheckNpe.checkEqual(((C8182031l) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrameData:%s,%s,%s,%s,%s", LIZ());
    }

    public C8182031l(long j, int i, int i2, float f, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = j;
        this.LJ = z;
    }
}
