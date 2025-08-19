package X;

import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CEY, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CEY {
    public static final void LIZ(final InterfaceC314440CEd interfaceC314440CEd) {
        final InterfaceC313390CAc interfaceC313390CAcR3;
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            interfaceC313390CAcR3 = interfaceC309940ByfLIZ.R3();
        } else {
            interfaceC313390CAcR3 = null;
        }
        InterfaceC309940Byf interfaceC309940ByfLIZ2 = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ2 != null) {
            interfaceC309940ByfLIZ2.R0(1, new C0C77() { // from class: X.0CEZ
                @Override // X.C0C77
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.C0C77
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.C0C77
                public final void LIZJ() {
                }

                @Override // X.C0C77
                public final String getCancelText() {
                    return "";
                }

                @Override // X.C0C77
                public final void onCancel() {
                    InterfaceC314440CEd interfaceC314440CEd2 = interfaceC314440CEd;
                    if (interfaceC314440CEd2 != null) {
                        interfaceC314440CEd2.LIZIZ();
                    }
                }

                @Override // X.C0C77
                public final void onConfirm() {
                    InterfaceC314440CEd interfaceC314440CEd2 = interfaceC314440CEd;
                    if (interfaceC314440CEd2 != null) {
                        interfaceC314440CEd2.LIZ();
                    }
                }

                @Override // X.C0C77
                public final String getConfirmText() {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b04);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    return strLJJIII;
                }

                @Override // X.C0C77
                public final C20993716yq getSurfaceView() {
                    InterfaceC313390CAc interfaceC313390CAc = interfaceC313390CAcR3;
                    if (interfaceC313390CAc != null) {
                        return new C20993716yq(interfaceC313390CAc);
                    }
                    return null;
                }
            }, "link_invite", false);
        }
    }
}
