package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16jj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20900016jj {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC20901816k1 LIZIZ;
    public InterfaceC20897816jN LIZJ;

    public final C20902216k5 LJIIJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.A2();
        }
        return null;
    }

    public final C20903316kG LJIIJJI() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLIIII();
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

    public final String LIZLLL() {
        C20898416jT c20898416jTYi1;
        String strLIZJ;
        InterfaceC20897816jN interfaceC20897816jN = this.LIZJ;
        if (interfaceC20897816jN == null || (c20898416jTYi1 = interfaceC20897816jN.Yi1()) == null || (strLIZJ = c20898416jTYi1.LIZJ()) == null) {
            return "";
        }
        return strLIZJ;
    }

    public final String LJFF() {
        C20897916jO c20897916jOYF0;
        InterfaceC20897816jN interfaceC20897816jN = this.LIZJ;
        if (interfaceC20897816jN != null && (c20897916jOYF0 = interfaceC20897816jN.YF0()) != null) {
            return c20897916jOYF0.LIZIZ();
        }
        return "";
    }

    public final C20906116ki LJIIIZ() {
        InterfaceC20893416if interfaceC20893416ifLLLLLLZZ;
        InterfaceC1162704Zy<? extends C20906116ki> interfaceC1162704ZyLJLLLL;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 == null || (interfaceC20893416ifLLLLLLZZ = interfaceC20901816k1.LLLLLLZZ()) == null || (interfaceC1162704ZyLJLLLL = interfaceC20893416ifLLLLLLZZ.LJLLLL()) == null) {
            return null;
        }
        return interfaceC1162704ZyLJLLLL.getValue();
    }

    public final String LIZ() {
        boolean z;
        int iLLILZ;
        InterfaceC20941316qO interfaceC20941316qOLIZ;
        C20902216k5 c20902216k5LJIIJ = LJIIJ();
        if (c20902216k5LJIIJ != null && c20902216k5LJIIJ.LJFF()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "2";
        }
        C20902216k5 c20902216k5LJIIJ2 = LJIIJ();
        if (c20902216k5LJIIJ2 != null && c20902216k5LJIIJ2.LJ()) {
            C20902216k5 c20902216k5LJIIJ3 = LJIIJ();
            if (c20902216k5LJIIJ3 != null && (interfaceC20941316qOLIZ = c20902216k5LJIIJ3.LIZ()) != null) {
                iLLILZ = interfaceC20941316qOLIZ.LLILZ();
                if (iLLILZ <= 1) {
                    return "2";
                }
            } else {
                iLLILZ = 2;
            }
            return String.valueOf(iLLILZ);
        }
        return "0";
    }

    public final String LIZIZ() {
        C20902216k5 c20902216k5LJIIJ;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20893416if interfaceC20893416ifLLLLLLZZ;
        InterfaceC1162204Zt<String> interfaceC1162204ZtFY0;
        String value;
        C20902216k5 c20902216k5LJIIJ2 = LJIIJ();
        if (c20902216k5LJIIJ2 == null || !c20902216k5LJIIJ2.LJ() || (c20902216k5LJIIJ = LJIIJ()) == null || c20902216k5LJIIJ.LJIIIIZZ() <= 2 || (interfaceC20901816k1 = this.LIZIZ) == null || (interfaceC20893416ifLLLLLLZZ = interfaceC20901816k1.LLLLLLZZ()) == null || (interfaceC1162204ZtFY0 = interfaceC20893416ifLLLLLLZZ.FY0()) == null || (value = interfaceC1162204ZtFY0.getValue()) == null) {
            return "";
        }
        return value;
    }

    public final String LJI() {
        boolean zOz0;
        C20910916lU c20910916lUT2;
        C20909616lH c20909616lH;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        InterfaceC20912116lg interfaceC20912116lgU1 = null;
        if (interfaceC20901816k1 != null) {
            interfaceC20912116lgU1 = interfaceC20901816k1.U1();
        }
        boolean z = false;
        if (interfaceC20912116lgU1 != null) {
            zOz0 = interfaceC20912116lgU1.oz0();
        } else {
            zOz0 = false;
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
        if (interfaceC20901816k12 != null && (c20910916lUT2 = interfaceC20901816k12.t2()) != null && (c20909616lH = c20910916lUT2.e) != null) {
            z = c20909616lH.LJFF;
        }
        if (zOz0 | z) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public final String LJII() {
        UILayout uILayoutLIZIZ;
        C20902216k5 c20902216k5LJIIJ = LJIIJ();
        if (c20902216k5LJIIJ != null) {
            uILayoutLIZIZ = c20902216k5LJIIJ.LIZIZ();
        } else {
            uILayoutLIZIZ = null;
        }
        if (uILayoutLIZIZ == UILayout.Normal) {
            return "equal";
        }
        if (uILayoutLIZIZ == UILayout.Enlarge) {
            return "focus";
        }
        if (uILayoutLIZIZ == UILayout.FULL) {
            return "floating";
        }
        return "";
    }

    public final String LJIILIIL() {
        InterfaceC20941316qO interfaceC20941316qOLIZ;
        C17G4 roomContext;
        IRoomBase iRoomBaseSF0;
        IBaseUser owner;
        String idString;
        C20902216k5 c20902216k5LJIIJ = LJIIJ();
        if (c20902216k5LJIIJ != null) {
            interfaceC20941316qOLIZ = c20902216k5LJIIJ.LIZ();
        } else {
            interfaceC20941316qOLIZ = null;
        }
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZ;
        if (interfaceC1487320ohL == null || (roomContext = interfaceC1487320ohL.getRoomContext()) == null || (iRoomBaseSF0 = roomContext.sF0()) == null || (owner = iRoomBaseSF0.getOwner()) == null || (idString = owner.getIdString()) == null || interfaceC20941316qOLIZ == null || !interfaceC20941316qOLIZ.LLILLJJLI(idString)) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006f A[PHI: r0
      0x006f: PHI (r0v8 java.lang.String) = (r0v7 java.lang.String), (r0v12 java.lang.String) binds: [B:36:0x006c, B:27:0x0055] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ() {
        /*
            r6 = this;
            X.16kG r0 = r6.LJIIJJI()
            r5 = 1
            if (r0 == 0) goto L39
            boolean r0 = r0.LJIIZILJ()
            if (r0 != r5) goto L39
            r0 = 1
        Le:
            java.lang.String r4 = ""
            if (r0 != 0) goto L3b
            X.16hf r3 = X.C20887216hf.LIZ
            r3.getClass()
            kotlin.properties.ReadOnlyProperty r2 = X.C20887216hf.LJFF
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C20887216hf.LIZIZ
            r0 = 3
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3b
            X.16jN r0 = r6.LIZJ
            if (r0 == 0) goto L38
            X.16jO r0 = r0.YF0()
            if (r0 == 0) goto L38
            java.lang.String r4 = r0.getConnectionType()
        L38:
            return r4
        L39:
            r0 = 0
            goto Le
        L3b:
            X.16k5 r0 = r6.LJIIJ()
            if (r0 == 0) goto L58
            boolean r0 = r0.LJFF()
            if (r0 != r5) goto L58
            X.16k1 r0 = r6.LIZIZ
            if (r0 == 0) goto L57
            com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService r0 = r0.m()
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.sf1()
            if (r0 != 0) goto L6f
        L57:
            return r4
        L58:
            X.16k5 r0 = r6.LJIIJ()
            if (r0 == 0) goto L57
            boolean r0 = r0.LJ()
            if (r0 != r5) goto L57
            X.16ki r0 = r6.LJIIIZ()
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.LJIIJJI
            if (r0 != 0) goto L6f
            return r4
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20900016jj.LIZJ():java.lang.String");
    }

    public final String LJIIZILJ() {
        C20900116jk c20900116jkI;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        C20900116jk c20900116jkI2 = null;
        if (interfaceC20901816k1 != null) {
            c20900116jkI2 = interfaceC20901816k1.i();
        }
        if (c20900116jkI2 != null && c20900116jkI2.LIZLLL()) {
            return "pve";
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
        if (interfaceC20901816k12 != null && (c20900116jkI = interfaceC20901816k12.i()) != null && c20900116jkI.LIZJ()) {
            return "pk";
        }
        C20902216k5 c20902216k5LJIIJ = LJIIJ();
        if (c20902216k5LJIIJ != null && c20902216k5LJIIJ.LIZJ()) {
            return "connection";
        }
        C0QIV interactAudienceService = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getInteractAudienceService();
        if (interactAudienceService != null && interactAudienceService.LIZ()) {
            return "audience_connection";
        }
        C210137174y c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
        if ((c210137174yNj != null && c210137174yNj.LJIILLIIL() > 0) || C20905316ka.LIZIZ() > 0) {
            return "audience_connection";
        }
        return "live";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJIIIIZZ() {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20900016jj.LJIIIIZZ():java.util.Map");
    }

    public final String LJIILJJIL(int i) {
        boolean z;
        C20902216k5 c20902216k5LJIIJ = LJIIJ();
        boolean z2 = true;
        if (c20902216k5LJIIJ != null && c20902216k5LJIIJ.LJ()) {
            z = true;
        } else {
            z = false;
        }
        C20902216k5 c20902216k5LJIIJ2 = LJIIJ();
        if (c20902216k5LJIIJ2 == null || !c20902216k5LJIIJ2.LJFF()) {
            z2 = false;
        }
        return LJIILL(i, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(java.util.Map<java.lang.String, java.lang.String> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.16k5 r0 = r3.LJIIJ()
            if (r0 == 0) goto L3d
            boolean r1 = r0.LJFF()
            r0 = 1
            if (r1 != r0) goto L3d
        L12:
            java.lang.String r2 = "connection_sub_type"
            java.lang.String r1 = "connection_type"
            if (r0 == 0) goto L2e
            java.lang.String r0 = r3.LIZJ()
            r4.put(r1, r0)
            java.lang.String r0 = ""
            r4.put(r2, r0)
        L24:
            java.lang.String r1 = "anchor_connect_status"
            java.lang.String r0 = r3.LIZ()
            r4.put(r1, r0)
            return
        L2e:
            java.lang.String r0 = r3.LIZJ()
            r4.put(r1, r0)
            java.lang.String r0 = r3.LIZIZ()
            r4.put(r2, r0)
            goto L24
        L3d:
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20900016jj.LJIILLIIL(java.util.Map):void");
    }

    public static String LJ(Integer num) {
        if (num == null) {
            return "";
        }
        if (num.intValue() == 12) {
            return "invite_success";
        }
        if (num.intValue() == 0) {
            return "routine";
        }
        if (num.intValue() == 6) {
            return "seckill";
        }
        if (num.intValue() == 4) {
            return "oncemore";
        }
        if (num.intValue() == 11) {
            return "room_close";
        }
        if (num.intValue() == 8) {
            return "rtc_disconnect";
        }
        if (num.intValue() == 1) {
            return "disconnect";
        }
        if (num.intValue() == 13) {
            return "invite_success";
        }
        if (num.intValue() != 14 && num.intValue() != 16) {
            return "";
        }
        return "switch";
    }

    public C20900016jj(C20900616jp c20900616jp, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = c20900616jp;
    }

    public final String LJIILL(int i, boolean z, boolean z2) {
        C20903316kG c20903316kGLJIIJJI;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ;
        int iIntValue;
        String strLJJIIZI;
        C20921316nA c20921316nAC2;
        InterfaceC20893416if interfaceC20893416ifLLLLLLZZ;
        InterfaceC1162204Zt<Integer> inviteType;
        if (z) {
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
            if (interfaceC20901816k1 != null && interfaceC20901816k1.LLLLLLZZ() != null) {
                InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
                if (interfaceC20901816k12 != null && (interfaceC20893416ifLLLLLLZZ = interfaceC20901816k12.LLLLLLZZ()) != null && (inviteType = interfaceC20893416ifLLLLLLZZ.getInviteType()) != null) {
                    iIntValue = inviteType.getValue().intValue();
                } else {
                    iIntValue = 0;
                }
                C20906116ki c20906116kiLJIIIZ = LJIIIZ();
                if (c20906116kiLJIIIZ != null) {
                    if (iIntValue == 13) {
                        InterfaceC20901816k1 interfaceC20901816k13 = this.LIZIZ;
                        if (interfaceC20901816k13 != null && (c20921316nAC2 = interfaceC20901816k13.c2()) != null) {
                            strLJJIIZI = c20921316nAC2.LJJIIZI(c20906116kiLJIIIZ.LJIIJ);
                        } else {
                            strLJJIIZI = null;
                        }
                        if (!Intrinsics.areEqual(strLJJIIZI, "inviter")) {
                            return UserListInviteType.LIZ(iIntValue, null);
                        }
                        return "active";
                    }
                    if (C20964416u7.LIZJ(c20906116kiLJIIIZ.LIZJ)) {
                        return "random";
                    }
                    if (c20906116kiLJIIIZ.LIZJ != 1 && c20906116kiLJIIIZ.LJIJI) {
                        return "active";
                    }
                    if (iIntValue != 101) {
                        if (iIntValue != 102) {
                            return UserListInviteType.LIZ(iIntValue, null);
                        }
                        return "recommend";
                    }
                    return "mutual_follow";
                }
                return "";
            }
            return "";
        }
        if (z2) {
            C20903316kG c20903316kGLJIIJJI2 = LJIIJJI();
            if (c20903316kGLJIIJJI2 != null && c20903316kGLJIIJJI2.LJIIIZ() != null && (c20903316kGLJIIJJI = LJIIJJI()) != null && (iPKLinkBizDataServiceLJIIIZ = c20903316kGLJIIJJI.LJIIIZ()) != null && iPKLinkBizDataServiceLJIIIZ.dh1()) {
                return "active";
            }
            return UserListInviteType.LIZ(i, null);
        }
        return "";
    }
}
