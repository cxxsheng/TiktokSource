package X;

import androidx.compose.ui.unit.LayoutDirection;

/* renamed from: X.0F3G, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F3G implements InterfaceC387450F0y, InterfaceC387460F0z {
    public final float LIZ = 0;

    public final String toString() {
        return "Arrangement#SpaceAround";
    }

    @Override // X.InterfaceC387450F0y, X.InterfaceC387460F0z
    public final float LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC387460F0z
    public final void LIZIZ(InterfaceC371120Ea3 interfaceC371120Ea3, int i, int[] iArr, int[] iArr2) {
        C0F3B.LIZLLL(i, iArr, iArr2, false);
    }

    @Override // X.InterfaceC387450F0y
    public final void LIZJ(InterfaceC371120Ea3 interfaceC371120Ea3, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        if (layoutDirection == LayoutDirection.Ltr) {
            C0F3B.LIZLLL(i, iArr, iArr2, false);
        } else {
            C0F3B.LIZLLL(i, iArr, iArr2, true);
        }
    }
}
