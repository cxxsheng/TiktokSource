package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576360r0x {
    @JvmStatic
    public static C1576350r0w LIZ() {
        InterfaceC1702406ep<C1576350r0w> interfaceC1702406epG11;
        Intrinsics.checkNotNullParameter(C1578090r3k.LIZ, "<this>");
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(null, null);
        if (interfaceC1583400rCJLIZ == null || (interfaceC1702406epG11 = interfaceC1583400rCJLIZ.G11()) == null) {
            return null;
        }
        return interfaceC1702406epG11.getValue();
    }

    @JvmStatic
    public static void LIZLLL() {
        InterfaceC1702406ep<C1576350r0w> interfaceC1702406epG11;
        C1576350r0w value;
        Intrinsics.checkNotNullParameter(C1578090r3k.LIZ, "<this>");
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(null, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epG11 = interfaceC1583400rCJLIZ.G11()) != null && (value = interfaceC1702406epG11.getValue()) != null) {
            value.LIZ();
        }
    }

    @JvmStatic
    public static void LIZIZ() {
        InterfaceC1702406ep<C1576350r0w> interfaceC1702406epG11;
        C1576350r0w value;
        Intrinsics.checkNotNullParameter(C1578090r3k.LIZ, "<this>");
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(null, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epG11 = interfaceC1583400rCJLIZ.G11()) != null && (value = interfaceC1702406epG11.getValue()) != null) {
            value.LJIIJ++;
        }
    }

    @JvmStatic
    public static void LJ() {
        InterfaceC1702406ep<C1576350r0w> interfaceC1702406epG11;
        C1576350r0w value;
        Intrinsics.checkNotNullParameter(C1578090r3k.LIZ, "<this>");
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(null, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epG11 = interfaceC1583400rCJLIZ.G11()) != null && (value = interfaceC1702406epG11.getValue()) != null) {
            value.LJI = true;
            value.LJII = System.currentTimeMillis();
            value.LJIIIIZZ = 0;
            value.LJIIIZ = 0;
        }
    }

    @JvmStatic
    public static void LJFF() {
        InterfaceC1702406ep<C1576350r0w> interfaceC1702406epG11;
        C1576350r0w value;
        Intrinsics.checkNotNullParameter(C1578090r3k.LIZ, "<this>");
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(null, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epG11 = interfaceC1583400rCJLIZ.G11()) != null && (value = interfaceC1702406epG11.getValue()) != null) {
            value.LJIIJJI++;
        }
    }

    @JvmStatic
    public static void LIZJ(boolean z) {
        InterfaceC1702406ep<C1576350r0w> interfaceC1702406epG11;
        C1576350r0w value;
        Intrinsics.checkNotNullParameter(C1578090r3k.LIZ, "<this>");
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(null, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epG11 = interfaceC1583400rCJLIZ.G11()) != null && (value = interfaceC1702406epG11.getValue()) != null && value.LJI) {
            if (z) {
                value.LJIIIZ++;
            } else {
                value.LJIIIIZZ++;
            }
        }
    }
}
