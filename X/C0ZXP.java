package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZXP, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZXP {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZXP) {
            return CheckNpe.checkEqual(((C0ZXP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmoothSwitchCmdInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C0ZXP() {
        this("", "", "", 0L, 5000);
    }

    public C0ZXP(String preReslolution, String afterResolution, String switchStrategy, long j, int i) {
        Intrinsics.checkNotNullParameter(preReslolution, "preReslolution");
        Intrinsics.checkNotNullParameter(afterResolution, "afterResolution");
        Intrinsics.checkNotNullParameter(switchStrategy, "switchStrategy");
        this.LIZ = preReslolution;
        this.LIZIZ = afterResolution;
        this.LIZJ = switchStrategy;
        this.LIZLLL = j;
        this.LJ = i;
    }
}
