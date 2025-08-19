package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301651EwK {
    public final long LIZ;
    public final Pair<Float, Float> LIZIZ;
    public final Pair<Float, Float> LIZJ;
    public final Pair<Float, Float> LIZLLL;
    public final Pair<Float, Float> LJ;
    public final long LJFF;

    public C2301651EwK() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301651EwK) {
            return CheckNpe.checkEqual(((C2301651EwK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchAvatarAnimateParam:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2301651EwK(Pair alphaPair, Pair scaleXPair, Pair scaleYPair, Pair translateXPair) {
        Intrinsics.checkNotNullParameter(alphaPair, "alphaPair");
        Intrinsics.checkNotNullParameter(scaleXPair, "scaleXPair");
        Intrinsics.checkNotNullParameter(scaleYPair, "scaleYPair");
        Intrinsics.checkNotNullParameter(translateXPair, "translateXPair");
        this.LIZ = 250L;
        this.LIZIZ = alphaPair;
        this.LIZJ = scaleXPair;
        this.LIZLLL = scaleYPair;
        this.LJ = translateXPair;
        this.LJFF = 0L;
    }
}
