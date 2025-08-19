package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904050ZRw {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C904050ZRw) {
            return CheckNpe.checkEqual(((C904050ZRw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XplayPerfPanelView$DebugPerfData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C904050ZRw(String avgCpu, String avgGpu, String avgMem, String avgStutter, String avgFps, String maxTemperature) {
        Intrinsics.checkNotNullParameter(avgCpu, "avgCpu");
        Intrinsics.checkNotNullParameter(avgGpu, "avgGpu");
        Intrinsics.checkNotNullParameter(avgMem, "avgMem");
        Intrinsics.checkNotNullParameter(avgStutter, "avgStutter");
        Intrinsics.checkNotNullParameter(avgFps, "avgFps");
        Intrinsics.checkNotNullParameter(maxTemperature, "maxTemperature");
        this.LIZ = avgCpu;
        this.LIZIZ = avgGpu;
        this.LIZJ = avgMem;
        this.LIZLLL = avgStutter;
        this.LJ = avgFps;
        this.LJFF = maxTemperature;
    }
}
