package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20977916wI {
    public final C20954816sZ LIZ;
    public final C170L LIZIZ;
    public final C170M LIZJ;
    public final C170M LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20977916wI) {
            return CheckNpe.checkEqual(((C20977916wI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LayoutConfigFrame:%s,%s,%s,%s", LIZ());
    }

    public C20977916wI(C20954816sZ state, C170L displayRegion, C170M mixStreamRegion, C170M seiRegion) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(displayRegion, "displayRegion");
        Intrinsics.checkNotNullParameter(mixStreamRegion, "mixStreamRegion");
        Intrinsics.checkNotNullParameter(seiRegion, "seiRegion");
        this.LIZ = state;
        this.LIZIZ = displayRegion;
        this.LIZJ = mixStreamRegion;
        this.LIZLLL = seiRegion;
    }
}
