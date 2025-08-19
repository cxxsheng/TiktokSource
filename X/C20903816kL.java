package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16kL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20903816kL {
    public static final C20904016kN LIZJ = new C20904016kN();
    public final InterfaceC20901816k1 LIZ;
    public InterfaceC20897816jN LIZIZ;

    public final InterfaceC20938316pu LIZIZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLILIL();
        }
        return null;
    }

    public final IPKLinkBizDataService LJIIIZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.m();
        }
        return null;
    }

    public final C20903316kG LJIIJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLIIII();
        }
        return null;
    }

    public final String LJIIJJI() {
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20919816mv interfaceC20919816mvLLLLZIL;
        String requestId;
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        if (interfaceC20901816k12 == null || interfaceC20901816k12.LLLLZIL() == null || (interfaceC20901816k1 = this.LIZ) == null || (interfaceC20919816mvLLLLZIL = interfaceC20901816k1.LLLLZIL()) == null || (requestId = interfaceC20919816mvLLLLZIL.getRequestId()) == null) {
            return "";
        }
        return requestId;
    }

    public final String LJ() {
        InterfaceC20938316pu interfaceC20938316puLIZIZ;
        String linkMicId;
        C20903316kG c20903316kGLJIIJ = LJIIJ();
        boolean z = false;
        if (c20903316kGLJIIJ != null && c20903316kGLJIIJ.LJIIZILJ()) {
            z = true;
        }
        if (!z || (interfaceC20938316puLIZIZ = LIZIZ()) == null || (linkMicId = interfaceC20938316puLIZIZ.getLinkMicId()) == null) {
            return "";
        }
        return linkMicId;
    }

    public final String LJII() {
        InterfaceC20938316pu interfaceC20938316puLIZIZ;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20907116ks interfaceC20907116ksQ0;
        String strLLILII;
        C20903316kG c20903316kGLJIIJ = LJIIJ();
        if (c20903316kGLJIIJ == null || !c20903316kGLJIIJ.LJIIZILJ() || (interfaceC20938316puLIZIZ = LIZIZ()) == null || !interfaceC20938316puLIZIZ.T1() || (interfaceC20901816k1 = this.LIZ) == null || (interfaceC20907116ksQ0 = interfaceC20901816k1.q0()) == null || (strLLILII = interfaceC20907116ksQ0.LLILII()) == null) {
            return "";
        }
        return strLLILII;
    }

    public final long LIZJ() {
        C20902216k5 c20902216k5A2;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20893516ig c20893516igU2;
        C20902216k5 c20902216k5A22;
        InterfaceC20882216gr interfaceC20882216grLLLLLLLLL;
        C20903316kG c20903316kGLJIIJ = LJIIJ();
        if (c20903316kGLJIIJ != null && c20903316kGLJIIJ.LJIIZILJ()) {
            InterfaceC20938316pu interfaceC20938316puLIZIZ = LIZIZ();
            if (interfaceC20938316puLIZIZ != null) {
                return interfaceC20938316puLIZIZ.getChannelId();
            }
            return 0L;
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        if (interfaceC20901816k12 != null && (c20902216k5A22 = interfaceC20901816k12.A2()) != null && c20902216k5A22.LJFF()) {
            InterfaceC20901816k1 interfaceC20901816k13 = this.LIZ;
            if (interfaceC20901816k13 != null && (interfaceC20882216grLLLLLLLLL = interfaceC20901816k13.LLLLLLLLL()) != null) {
                return interfaceC20882216grLLLLLLLLL.q2();
            }
            return 0L;
        }
        InterfaceC20901816k1 interfaceC20901816k14 = this.LIZ;
        if (interfaceC20901816k14 != null && (c20902216k5A2 = interfaceC20901816k14.A2()) != null && c20902216k5A2.LJ() && (interfaceC20901816k1 = this.LIZ) != null && (c20893516igU2 = interfaceC20901816k1.u2()) != null) {
            return c20893516igU2.LIZ();
        }
        return 0L;
    }

    public final String LIZLLL() {
        int iLIZ;
        AbstractC20930616of abstractC20930616ofLJFF;
        C20905716ke pkService;
        C20903316kG c20903316kGLJIIJ = LJIIJ();
        if (c20903316kGLJIIJ != null) {
            iLIZ = c20903316kGLJIIJ.LIZ();
        } else {
            iLIZ = 0;
        }
        String str = "random_pk";
        if (iLIZ > 0) {
            InterfaceC20897816jN interfaceC20897816jN = this.LIZIZ;
            if (interfaceC20897816jN != null && (pkService = interfaceC20897816jN.getPkService()) != null) {
                abstractC20930616ofLJFF = pkService.LJFF();
            } else {
                abstractC20930616ofLJFF = C20930916oi.LIZIZ;
            }
            IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
            if (iPKLinkBizDataServiceLJIIIZ != null) {
                C20881816gn c20881816gnBf = iPKLinkBizDataServiceLJIIIZ.Bf();
                if (c20881816gnBf.LJ.length() > 0) {
                    return c20881816gnBf.LJ;
                }
                return C20904016kN.LIZ(c20881816gnBf.LIZ);
            }
            if (LJIIIIZZ() == 0) {
                str = "manual_pk";
            } else if (LJIIIIZZ() != 1 && LJIIIIZZ() != 3) {
                str = LJIIIIZZ() == 100 ? "npk" : "";
            }
            if (abstractC20930616ofLJFF instanceof C20931016oj) {
                return "manual_link";
            }
        } else if (LJIIIIZZ() != 1) {
            return "manual_link";
        }
        return str;
    }

    public final int LJFF() {
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20907116ks interfaceC20907116ksQ0;
        C20903316kG c20903316kGLJIIJ = LJIIJ();
        if (c20903316kGLJIIJ == null || !c20903316kGLJIIJ.LJIIZILJ()) {
            return 0;
        }
        InterfaceC20938316pu interfaceC20938316puLIZIZ = LIZIZ();
        if (interfaceC20938316puLIZIZ != null && interfaceC20938316puLIZIZ.S1()) {
            IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
            if (iPKLinkBizDataServiceLJIIIZ == null) {
                return 0;
            }
            return iPKLinkBizDataServiceLJIIIZ.Bf().LIZIZ;
        }
        InterfaceC20938316pu interfaceC20938316puLIZIZ2 = LIZIZ();
        if (interfaceC20938316puLIZIZ2 == null || !interfaceC20938316puLIZIZ2.T1() || (interfaceC20901816k1 = this.LIZ) == null || (interfaceC20907116ksQ0 = interfaceC20901816k1.q0()) == null) {
            return 0;
        }
        return interfaceC20907116ksQ0.getInviteType();
    }

    public final String LJI() {
        boolean z;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20907116ks interfaceC20907116ksQ0;
        String str;
        C20903316kG c20903316kGLJIIJ = LJIIJ();
        if (c20903316kGLJIIJ != null && c20903316kGLJIIJ.LJIIZILJ()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        InterfaceC20938316pu interfaceC20938316puLIZIZ = LIZIZ();
        if (interfaceC20938316puLIZIZ != null && interfaceC20938316puLIZIZ.S1()) {
            IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
            if (iPKLinkBizDataServiceLJIIIZ == null || (str = iPKLinkBizDataServiceLJIIIZ.Vv().LJ) == null) {
                return "";
            }
            return str;
        }
        InterfaceC20938316pu interfaceC20938316puLIZIZ2 = LIZIZ();
        if (interfaceC20938316puLIZIZ2 == null || !interfaceC20938316puLIZIZ2.T1() || (interfaceC20901816k1 = this.LIZ) == null || (interfaceC20907116ksQ0 = interfaceC20901816k1.q0()) == null) {
            return null;
        }
        return interfaceC20907116ksQ0.LLLFF();
    }

    public final int LJIIIIZZ() {
        boolean z;
        int iLIZ;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20882216gr interfaceC20882216grLLLLLLLLL;
        C20867916eY c20867916eYLLJJJJ;
        InterfaceC20901816k1 interfaceC20901816k12;
        InterfaceC20907116ks interfaceC20907116ksQ0;
        C20903316kG c20903316kGLJIIJ = LJIIJ();
        if (c20903316kGLJIIJ != null && c20903316kGLJIIJ.LJIIZILJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC20938316pu interfaceC20938316puLIZIZ = LIZIZ();
            if (interfaceC20938316puLIZIZ != null && interfaceC20938316puLIZIZ.S1()) {
                IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
                if (iPKLinkBizDataServiceLJIIIZ == null) {
                    return 0;
                }
                return iPKLinkBizDataServiceLJIIIZ.Bf().LIZ;
            }
            InterfaceC20938316pu interfaceC20938316puLIZIZ2 = LIZIZ();
            if (interfaceC20938316puLIZIZ2 == null || !interfaceC20938316puLIZIZ2.T1() || (interfaceC20901816k12 = this.LIZ) == null || (interfaceC20907116ksQ0 = interfaceC20901816k12.q0()) == null) {
                return 0;
            }
            return interfaceC20907116ksQ0.getMatchType();
        }
        C20903316kG c20903316kGLJIIJ2 = LJIIJ();
        if (c20903316kGLJIIJ2 == null) {
            return 0;
        }
        InterfaceC20901816k1 interfaceC20901816k13 = c20903316kGLJIIJ2.LIZIZ;
        if (interfaceC20901816k13 != null && (c20867916eYLLJJJJ = interfaceC20901816k13.LLJJJJ()) != null) {
            iLIZ = c20867916eYLLJJJJ.LIZ();
        } else {
            iLIZ = 0;
        }
        boolean zLIZ = C20863616dr.LIZ(iLIZ, 4);
        C17G4 c17g4 = c20903316kGLJIIJ2.LIZJ;
        if ((c17g4 != null && c17g4.Qv()) || !zLIZ || (interfaceC20901816k1 = this.LIZ) == null || (interfaceC20882216grLLLLLLLLL = interfaceC20901816k1.LLLLLLLLL()) == null) {
            return 0;
        }
        return interfaceC20882216grLLLLLLLLL.h5();
    }

    public C20903816kL(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public final void LJIIL(C20936016pX logFilterBuilder) {
        Intrinsics.checkNotNullParameter(logFilterBuilder, "logFilterBuilder");
        logFilterBuilder.LIZ(new AObjectS332S0100000_43(this, 403));
    }

    public final void LIZ(C20936016pX logFilterBuilder) {
        Intrinsics.checkNotNullParameter(logFilterBuilder, "logFilterBuilder");
        AObjectS332S0100000_43 aObjectS332S0100000_43 = new AObjectS332S0100000_43(this, 402);
        final C21057217Lr c21057217LrZD = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).zD();
        aObjectS332S0100000_43.invoke(new InterfaceC20904116kO(c21057217LrZD) { // from class: X.17Lt
            public final InterfaceC21057517Lu LIZ;

            @Override // X.InterfaceC20904116kO
            public final void LJ() {
                this.LIZ.LJ();
            }

            @Override // X.InterfaceC20904116kO
            public final void LJIIIIZZ() {
                this.LIZ.LJIIIIZZ();
            }

            @Override // X.InterfaceC20904116kO
            public final void LJIIIZ() {
                this.LIZ.LJIIIZ();
            }

            @Override // X.InterfaceC20904116kO
            public final void LIZ(String str) {
                this.LIZ.LIZ(str);
            }

            @Override // X.InterfaceC20904116kO
            public final void LIZJ(long j) {
                this.LIZ.LIZJ(j);
            }

            @Override // X.InterfaceC20904116kO
            public final void LIZLLL(String str) {
                this.LIZ.LIZLLL(str);
            }

            @Override // X.InterfaceC20904116kO
            public final void LJFF(String str) {
                this.LIZ.LJFF(str);
            }

            @Override // X.InterfaceC20904116kO
            public final void LJI(boolean z) {
                this.LIZ.LJI(z);
            }

            {
                Intrinsics.checkNotNullParameter(c21057217LrZD, "anchorLinkLog");
                this.LIZ = c21057217LrZD;
            }

            @Override // X.InterfaceC20904116kO
            public final void LIZIZ(String connectionType) {
                Intrinsics.checkNotNullParameter(connectionType, "connectionType");
                this.LIZ.LIZIZ(connectionType);
            }

            @Override // X.InterfaceC20904116kO
            public final void LJII(String inviteeList) {
                Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
                this.LIZ.LJII(inviteeList);
            }
        });
        ((ArrayList) logFilterBuilder.LIZ).add(c21057217LrZD.LIZ);
    }
}
