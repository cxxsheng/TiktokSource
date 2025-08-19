package X;

import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardDiggInteractExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardSectionLocationExp;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687300ttt {
    public final boolean LIZ;
    public final C1687330ttw LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C1687300ttt() {
        this(null, false, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1687300ttt) {
            return CheckNpe.checkEqual(((C1687300ttt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DescConfig:%s,%s,%s,%s", LIZ());
    }

    public C1687300ttt(C1687330ttw diggConfig, boolean z, int i) {
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if ((i & 1) != 0 && CardSectionLocationExp.LIZ().LIZJ() == 5) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 2) != 0) {
            if (CardSectionLocationExp.LIZ().LIZ() == 5) {
                z3 = true;
            } else {
                z3 = false;
            }
            diggConfig = new C1687330ttw(z3, CardDiggInteractExp.LIZIZ, 8);
        }
        if ((i & 4) != 0 && CardSectionLocationExp.LIZ().LIZIZ() == 5) {
            z4 = true;
        }
        z = (i & 8) != 0 ? true : z;
        Intrinsics.checkNotNullParameter(diggConfig, "diggConfig");
        this.LIZ = z2;
        this.LIZIZ = diggConfig;
        this.LIZJ = z4;
        this.LIZLLL = z;
    }
}
