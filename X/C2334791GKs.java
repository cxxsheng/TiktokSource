package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334791GKs {
    public final String LIZ;
    public final C2334781GKr LIZIZ;
    public final C2334781GKr LIZJ;
    public final boolean LIZLLL;
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2334791GKs) {
            return CheckNpe.checkEqual(((C2334791GKs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MetricManager$StageInfo:%s,%s,%s,%s", LIZ());
    }

    public C2334791GKs(String name, C2334781GKr startStage, C2334781GKr endStage) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(startStage, "startStage");
        Intrinsics.checkNotNullParameter(endStage, "endStage");
        this.LIZ = name;
        this.LIZIZ = startStage;
        this.LIZJ = endStage;
        this.LIZLLL = true;
        this.LJ = endStage.LIZIZ - startStage.LIZIZ;
    }
}
