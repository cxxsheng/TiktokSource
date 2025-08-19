package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1ErZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2298701ErZ {
    public static final /* synthetic */ int LJI = 0;
    public final float LIZ;
    public final float LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), null, null, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), null, null, Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2298701ErZ) {
            return CheckNpe.checkEqual(((C2298701ErZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LatexMathTheme:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2298701ErZ(C2298721Erb c2298721Erb) {
        float f;
        float f2 = 0.0f;
        if (0.0f > 0) {
            f = 0.0f;
        } else {
            f = c2298721Erb.LJ;
            f2 = c2298721Erb.LJ;
        }
        boolean z = c2298721Erb.LIZ;
        int i = c2298721Erb.LIZJ;
        i = i <= 0 ? c2298721Erb.LIZIZ : i;
        int i2 = c2298721Erb.LIZLLL;
        i2 = i2 <= 0 ? c2298721Erb.LIZIZ : i2;
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = z;
        this.LIZLLL = 17;
        this.LJ = i;
        this.LJFF = i2;
    }
}
