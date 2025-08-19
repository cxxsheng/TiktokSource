package X;

import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rhp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707180Rhp {
    public final C707430RiE<SlipEffect> LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public C707180Rhp() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C707180Rhp) {
            return CheckNpe.checkEqual(((C707180Rhp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChangeSlideDataEvent:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C707180Rhp(C707430RiE slideResult, String enterMethod, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? false : z2;
        z3 = (i & 16) != 0 ? true : z3;
        z4 = (i & 64) != 0 ? false : z4;
        Intrinsics.checkNotNullParameter(slideResult, "slideResult");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = slideResult;
        this.LIZIZ = enterMethod;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = false;
        this.LJI = z4;
    }
}
