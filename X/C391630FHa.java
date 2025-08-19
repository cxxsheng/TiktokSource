package X;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391630FHa {
    public static C391640FHb LIZ(C391640FHb c391640FHb, LayoutDirection layoutDirection, C0FI8 c0fi8, InterfaceC371120Ea3 interfaceC371120Ea3, InterfaceC376370EiW interfaceC376370EiW) {
        if (c391640FHb != null && layoutDirection == c391640FHb.LIZ && Intrinsics.areEqual(c0fi8, c391640FHb.LIZIZ) && interfaceC371120Ea3.getDensity() == c391640FHb.LIZJ.getDensity() && interfaceC376370EiW == c391640FHb.LIZLLL) {
            return c391640FHb;
        }
        C391640FHb c391640FHb2 = C391640FHb.LJII;
        if (c391640FHb2 != null && layoutDirection == c391640FHb2.LIZ && Intrinsics.areEqual(c0fi8, c391640FHb2.LIZIZ) && interfaceC371120Ea3.getDensity() == c391640FHb2.LIZJ.getDensity() && interfaceC376370EiW == c391640FHb2.LIZLLL) {
            return c391640FHb2;
        }
        C391640FHb c391640FHb3 = new C391640FHb(layoutDirection, C0FI6.LIZ(c0fi8, layoutDirection), interfaceC371120Ea3, interfaceC376370EiW);
        C391640FHb.LJII = c391640FHb3;
        return c391640FHb3;
    }
}
