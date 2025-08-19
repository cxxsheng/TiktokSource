package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uGP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701260uGP {
    public static void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC1701410uGe interfaceC1701410uGe = C1701390uGc.LIZ;
        if (interfaceC1701410uGe != null) {
            interfaceC1701410uGe.LIZJ(message);
        }
    }

    public static void LIZIZ(String business, String message) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC1701410uGe interfaceC1701410uGe = C1701390uGc.LIZ;
        if (interfaceC1701410uGe != null) {
            interfaceC1701410uGe.info(business, message);
        }
    }
}
