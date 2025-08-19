package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMH, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TMH {
    public final Pair<Integer, Integer> LIZ;
    public final Pair<Integer, Integer> LIZIZ;
    public final Pair<Integer, Integer> LIZJ;
    public final Pair<Integer, Integer> LIZLLL;
    public final Pair<Integer, Integer> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TMH) {
            return CheckNpe.checkEqual(((C0TMH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniWYSWYGExportSize:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0TMH(Pair pair, Pair pair2) {
        this(pair, pair2, new Pair(0, 0), new Pair(0, 0), new Pair(0, 0));
    }

    public C0TMH(Pair<Integer, Integer> outputSize, Pair<Integer, Integer> initCalculateSize, Pair<Integer, Integer> canvasExportSize, Pair<Integer, Integer> upSampleSize, Pair<Integer, Integer> downSampleSize) {
        Intrinsics.checkNotNullParameter(outputSize, "outputSize");
        Intrinsics.checkNotNullParameter(initCalculateSize, "initCalculateSize");
        Intrinsics.checkNotNullParameter(canvasExportSize, "canvasExportSize");
        Intrinsics.checkNotNullParameter(upSampleSize, "upSampleSize");
        Intrinsics.checkNotNullParameter(downSampleSize, "downSampleSize");
        this.LIZ = outputSize;
        this.LIZIZ = initCalculateSize;
        this.LIZJ = canvasExportSize;
        this.LIZLLL = upSampleSize;
        this.LJ = downSampleSize;
    }
}
