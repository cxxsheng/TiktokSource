package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.16kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20903316kG {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC20901816k1 LIZIZ;
    public final C17G4 LIZJ;

    public final boolean LJFF() {
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
        if (iPKLinkBizDataServiceLJIIIZ != null) {
            return iPKLinkBizDataServiceLJIIIZ.FF();
        }
        return false;
    }

    public final IMultiLiveCoreInfo LJII() {
        InterfaceC20894716is interfaceC20894716isLJIIJ = LJIIJ();
        if (interfaceC20894716isLJIIJ != null) {
            return interfaceC20894716isLJIIJ.LLLLLLIL();
        }
        return null;
    }

    public final IMultiRtcInfoBridge LJIIIIZZ() {
        InterfaceC20894716is interfaceC20894716isLJIIJ = LJIIJ();
        if (interfaceC20894716isLJIIJ != null) {
            return interfaceC20894716isLJIIJ.T2();
        }
        return null;
    }

    public final IPKLinkBizDataService LJIIIZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.m();
        }
        return null;
    }

    public final InterfaceC20894716is LJIIJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLLLJLJLL();
        }
        return null;
    }

    public final C20900016jj LJIIL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.s0();
        }
        return null;
    }

    public final String LJIILIIL() {
        String strNa1;
        InterfaceC20894716is interfaceC20894716isLJIIJ = LJIIJ();
        if (interfaceC20894716isLJIIJ == null || (strNa1 = interfaceC20894716isLJIIJ.na1()) == null) {
            return "";
        }
        return strNa1;
    }

    public final boolean LJIIZILJ() {
        C17G4 c17g4 = this.LIZJ;
        if (c17g4 != null) {
            return c17g4.Qv();
        }
        return false;
    }

    public final boolean LJIJJLI() {
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
        if (iPKLinkBizDataServiceLJIIIZ != null) {
            return iPKLinkBizDataServiceLJIIIZ.jb0();
        }
        return false;
    }

    public final String LJIL() {
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
        if (iPKLinkBizDataServiceLJIIIZ != null) {
            return iPKLinkBizDataServiceLJIIIZ.VQ0();
        }
        return null;
    }

    public final C20946116rA LJJ() {
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
        if (iPKLinkBizDataServiceLJIIIZ != null) {
            return iPKLinkBizDataServiceLJIIIZ.oX0();
        }
        return null;
    }

    public final IRoom LIZIZ() {
        C20924716ni c20924716niVv;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
        if (iPKLinkBizDataServiceLJIIIZ != null && (c20924716niVv = iPKLinkBizDataServiceLJIIIZ.Vv()) != null) {
            return c20924716niVv.LIZLLL;
        }
        return null;
    }

    public final long LJIIJJI() {
        InterfaceC20912116lg interfaceC20912116lgU1;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (interfaceC20912116lgU1 = interfaceC20901816k1.U1()) != null) {
            return interfaceC20912116lgU1.LJJJJLL();
        }
        return 0L;
    }

    public final IRoom LJIILJJIL() {
        C20924716ni c20924716niVv;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
        if (iPKLinkBizDataServiceLJIIIZ != null && (c20924716niVv = iPKLinkBizDataServiceLJIIIZ.Vv()) != null) {
            return c20924716niVv.LIZLLL;
        }
        return null;
    }

    public final boolean LJIJI() {
        int iLIZJ;
        InterfaceC20887716hk interfaceC20887716hkO;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (interfaceC20887716hkO = interfaceC20901816k1.O()) != null) {
            iLIZJ = interfaceC20887716hkO.LIZJ();
        } else {
            iLIZJ = 0;
        }
        return C20863616dr.LIZ(iLIZJ, 4);
    }

    public final int LIZ() {
        InterfaceC20882216gr interfaceC20882216grLLLLLLLLL;
        C20881816gn c20881816gnBf;
        if (LJIIZILJ()) {
            IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
            if (iPKLinkBizDataServiceLJIIIZ != null && (c20881816gnBf = iPKLinkBizDataServiceLJIIIZ.Bf()) != null) {
                return c20881816gnBf.LIZJ;
            }
            return 0;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (interfaceC20882216grLLLLLLLLL = interfaceC20901816k1.LLLLLLLLL()) != null) {
            return interfaceC20882216grLLLLLLLLL.duration();
        }
        return 0;
    }

    public final String LIZLLL() {
        InterfaceC20882216gr interfaceC20882216grLLLLLLLLL;
        C20924716ni c20924716niVv;
        if (LJIIZILJ()) {
            IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
            if (iPKLinkBizDataServiceLJIIIZ == null || (c20924716niVv = iPKLinkBizDataServiceLJIIIZ.Vv()) == null) {
                return null;
            }
            return c20924716niVv.LIZIZ;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 == null || (interfaceC20882216grLLLLLLLLL = interfaceC20901816k1.LLLLLLLLL()) == null) {
            return null;
        }
        return interfaceC20882216grLLLLLLLLL.lX0();
    }

    public final String LJIILL() {
        InterfaceC20882216gr interfaceC20882216grLLLLLLLLL;
        C20881816gn c20881816gnBf;
        String str;
        if (LJIIZILJ()) {
            IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
            if (iPKLinkBizDataServiceLJIIIZ != null && (c20881816gnBf = iPKLinkBizDataServiceLJIIIZ.Bf()) != null && (str = c20881816gnBf.LIZLLL) != null) {
                return str;
            }
        } else {
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
            if (interfaceC20901816k1 != null && (interfaceC20882216grLLLLLLLLL = interfaceC20901816k1.LLLLLLLLL()) != null) {
                interfaceC20882216grLLLLLLLLL.theme();
                return "";
            }
        }
        return "";
    }

    public final String LJIILLIIL() {
        String idString;
        String strA30;
        IBaseUser currentUser;
        C17PT c17pt = (C17PT) C658270Pl8.LIZ(C17PT.class);
        if (c17pt != null && (currentUser = c17pt.getCurrentUser()) != null) {
            idString = currentUser.getIdString();
        } else {
            idString = null;
        }
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
        if (iPKLinkBizDataServiceLJIIIZ != null) {
            if (LJFF()) {
                strA30 = iPKLinkBizDataServiceLJIIIZ.A30(LIZLLL(), idString);
            } else {
                strA30 = iPKLinkBizDataServiceLJIIIZ.A30(idString, LIZLLL());
            }
            if (strA30.length() > 0) {
                return strA30;
            }
            return "";
        }
        return "";
    }

    public final boolean LJIJJ() {
        InterfaceC20938316pu interfaceC20938316puLLILIL;
        LiveData<AbstractC20956016sl> liveDataCg;
        AbstractC20956016sl value;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20938316pu interfaceC20938316puLLILIL2;
        LiveData<AbstractC20956016sl> liveDataCg2;
        AbstractC20956016sl value2;
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
        if (interfaceC20901816k12 != null && (interfaceC20938316puLLILIL = interfaceC20901816k12.LLILIL()) != null && (liveDataCg = interfaceC20938316puLLILIL.Cg()) != null && (value = liveDataCg.getValue()) != null && C20903416kH.LIZ(value) && (interfaceC20901816k1 = this.LIZIZ) != null && (interfaceC20938316puLLILIL2 = interfaceC20901816k1.LLILIL()) != null && (liveDataCg2 = interfaceC20938316puLLILIL2.Cg()) != null && (value2 = liveDataCg2.getValue()) != null && value2.LIZLLL == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047 A[PHI: r0
      0x0047: PHI (r0v7 java.lang.String) = (r0v6 java.lang.String), (r0v13 java.lang.String) binds: [B:14:0x0037, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ() {
        /*
            r4 = this;
            X.14wA r3 = X.C20467514wA.LIZ
            r3.getClass()
            kotlin.properties.ReadOnlyProperty r2 = X.C20467514wA.LIZLLL
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C20467514wA.LIZIZ
            r0 = 1
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r1 = ""
            if (r0 == 0) goto L2d
            boolean r0 = r4.LJIIZILJ()
            if (r0 == 0) goto L3a
            X.16is r0 = r4.LJIIJ()
            if (r0 == 0) goto L2c
            java.lang.String r0 = r0.y30()
            if (r0 != 0) goto L47
        L2c:
            return r1
        L2d:
            X.16is r0 = r4.LJIIJ()
            if (r0 == 0) goto L2c
            java.lang.String r0 = r0.y30()
            if (r0 != 0) goto L47
            return r1
        L3a:
            java.lang.Class<X.16kZ> r0 = X.InterfaceC20905216kZ.class
            X.0P7M r0 = X.C658270Pl8.LIZ(r0)
            X.16kZ r0 = (X.InterfaceC20905216kZ) r0
            java.lang.String r1 = r0.getGuestAnchorLinkMicId()
            return r1
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20903316kG.LIZJ():java.lang.String");
    }

    public final int LJ() {
        C20902216k5 c20902216k5A2;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        C20900116jk c20900116jkI = null;
        if (interfaceC20901816k1 != null) {
            c20900116jkI = interfaceC20901816k1.i();
        }
        if (c20900116jkI != null && c20900116jkI.LIZJ()) {
            return IBattleLinkerInviteMessageExtra.InviteStatus.InviteStatusInPK.ordinal();
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
        if (interfaceC20901816k12 != null && (c20902216k5A2 = interfaceC20901816k12.A2()) != null && c20902216k5A2.LIZJ()) {
            return IBattleLinkerInviteMessageExtra.InviteStatus.InviteStatusInLinkMic.ordinal();
        }
        if (LJIIL() != null && C20905316ka.LIZIZ() > 0) {
            return IBattleLinkerInviteMessageExtra.InviteStatus.InviteStatusInAudienceLinkMic.ordinal();
        }
        return IBattleLinkerInviteMessageExtra.InviteStatus.InviteStatusUnknown.ordinal();
    }

    public final boolean LJIJ() {
        AbstractC20947716rQ abstractC20947716rQZf;
        C20867916eY c20867916eYLLJJJJ;
        int iLIZ;
        boolean z;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = LJIIIZ();
        if (iPKLinkBizDataServiceLJIIIZ == null || (abstractC20947716rQZf = iPKLinkBizDataServiceLJIIIZ.zf()) == null) {
            abstractC20947716rQZf = C20947616rP.LIZIZ;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null) {
            c20867916eYLLJJJJ = interfaceC20901816k1.LLJJJJ();
        } else {
            c20867916eYLLJJJJ = null;
        }
        if (c20867916eYLLJJJJ != null) {
            iLIZ = c20867916eYLLJJJJ.LIZ();
        } else {
            iLIZ = 0;
        }
        boolean zLIZ = C20863616dr.LIZ(iLIZ, 4);
        if (!(abstractC20947716rQZf instanceof C20947916rS) && !(abstractC20947716rQZf instanceof C20947816rR)) {
            z = false;
        } else {
            z = true;
        }
        C17G4 c17g4 = this.LIZJ;
        if (c17g4 == null || !c17g4.Qv()) {
            return false;
        }
        if (!z && !zLIZ) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJI() {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20903316kG.LJI():java.util.Map");
    }

    public C20903316kG(C20900616jp c20900616jp, InterfaceC1487320ohL interfaceC1487320ohL) {
        C17G4 roomContext;
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = c20900616jp;
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.LIZJ = roomContext;
    }
}
