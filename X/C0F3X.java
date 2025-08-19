package X;

import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.IntrinsicSizeModifier;

/* renamed from: X.0F3X, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F3X extends IntrinsicSizeModifier {
    public IntrinsicSize n;
    public boolean o;

    public C0F3X(IntrinsicSize intrinsicSize, boolean z) {
        this.n = intrinsicSize;
        this.o = z;
    }

    @Override // X.C0FI0
    public final int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        if (this.n == IntrinsicSize.Min) {
            return c0f4z.LJ(i);
        }
        return c0f4z.LJIILL(i);
    }

    @Override // X.C0FI0
    public final int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        if (this.n == IntrinsicSize.Min) {
            return c0f4z.LJ(i);
        }
        return c0f4z.LJIILL(i);
    }
}
