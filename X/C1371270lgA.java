package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lgA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371270lgA {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final double LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), this.LJFF, Double.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1371270lgA) {
            return CheckNpe.checkEqual(((C1371270lgA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserModifyTextHistory:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1371270lgA() {
        this("", 1, "", "", false, "", 0.0d);
    }

    public C1371270lgA(String effectId, int i, String backgroundColor, String foregroundColor, boolean z, String outlineColor, double d) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(foregroundColor, "foregroundColor");
        Intrinsics.checkNotNullParameter(outlineColor, "outlineColor");
        this.LIZ = effectId;
        this.LIZIZ = i;
        this.LIZJ = backgroundColor;
        this.LIZLLL = foregroundColor;
        this.LJ = z;
        this.LJFF = outlineColor;
        this.LJI = d;
    }
}
