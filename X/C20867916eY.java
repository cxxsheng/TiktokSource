package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16eY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20867916eY {
    public final InterfaceC20938116ps LIZ;
    public InterfaceC20897816jN LIZIZ;

    public final int LIZ() {
        int iLIZ;
        C20869916es c20869916esMh0;
        int multiInteractMode = this.LIZ.getMultiInteractMode();
        InterfaceC20897816jN interfaceC20897816jN = this.LIZIZ;
        if (interfaceC20897816jN != null && (c20869916esMh0 = interfaceC20897816jN.mh0()) != null) {
            iLIZ = c20869916esMh0.LIZ();
        } else {
            iLIZ = 0;
        }
        return multiInteractMode | iLIZ;
    }

    public final int LIZIZ() {
        int iLIZ;
        C20869916es c20869916esMh0;
        InterfaceC20897816jN interfaceC20897816jN = this.LIZIZ;
        if (interfaceC20897816jN != null && (c20869916esMh0 = interfaceC20897816jN.mh0()) != null) {
            iLIZ = c20869916esMh0.LIZ();
        } else {
            iLIZ = 0;
        }
        if (C20863616dr.LIZ(iLIZ, 4)) {
            return 1;
        }
        if (C20863616dr.LIZ(iLIZ, 64)) {
            return 7;
        }
        return ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getMultiLinkScene();
    }

    public C20867916eY(InterfaceC20938116ps revInternalService) {
        Intrinsics.checkNotNullParameter(revInternalService, "revInternalService");
        this.LIZ = revInternalService;
    }
}
