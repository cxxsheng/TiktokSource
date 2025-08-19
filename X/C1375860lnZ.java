package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375860lnZ {
    public final boolean LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1375860lnZ) {
            return CheckNpe.checkEqual(((C1375860lnZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadingState:%s,%s,%s,%s,%s", LIZ());
    }

    public C1375860lnZ(int i, String msg, boolean z, boolean z2, int i2) {
        i = (i2 & 4) != 0 ? 0 : i;
        z2 = (i2 & 16) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = z;
        this.LIZIZ = msg;
        this.LIZJ = i;
        this.LIZLLL = 0;
        this.LJ = z2;
    }
}
