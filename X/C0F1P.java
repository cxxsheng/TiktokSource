package X;

import androidx.compose.ui.unit.LayoutDirection;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0F1P, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F1P implements C0F24 {
    public final float LIZIZ;
    public final float LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0F1P) {
            return CheckNpe.checkEqual(((C0F1P) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BiasAlignment:%s,%s", LIZIZ());
    }

    public C0F1P(float f, float f2) {
        this.LIZIZ = f;
        this.LIZJ = f2;
    }

    @Override // X.C0F24
    public final long LIZ(long j, long j2, LayoutDirection layoutDirection) {
        float f;
        float f2 = (((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float fLIZIZ = (C0F47.LIZIZ(j2) - C0F47.LIZIZ(j)) / 2.0f;
        if (layoutDirection == LayoutDirection.Ltr) {
            f = this.LIZIZ;
        } else {
            f = (-1) * this.LIZIZ;
        }
        float f3 = 1;
        return C371070EZy.LIZ(MathKt__MathJVMKt.roundToInt(f2 * (f + f3)), MathKt__MathJVMKt.roundToInt(fLIZIZ * (f3 + this.LIZJ)));
    }
}
