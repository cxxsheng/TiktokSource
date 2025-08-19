package X;

import androidx.compose.ui.unit.LayoutDirection;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0F1R, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F1R implements InterfaceC387320F0l {
    public final float LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0F1R) {
            return CheckNpe.checkEqual(((C0F1R) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BiasAlignment$Horizontal:%s", LIZIZ());
    }

    public C0F1R(float f) {
        this.LIZ = f;
    }

    @Override // X.InterfaceC387320F0l
    public final int LIZ(int i, int i2, LayoutDirection layoutDirection) {
        float f;
        float f2 = (i2 - i) / 2.0f;
        if (layoutDirection == LayoutDirection.Ltr) {
            f = this.LIZ;
        } else {
            f = (-1) * this.LIZ;
        }
        return MathKt__MathJVMKt.roundToInt(f2 * (1 + f));
    }
}
