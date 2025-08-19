package X;

import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0BtK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306630BtK {
    @JvmStatic
    public static TeamFightContext LIZJ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C0C6Q.class);
        if (c1627510sLSLJFF instanceof TeamFightContext) {
            return (TeamFightContext) c1627510sLSLJFF;
        }
        return null;
    }

    public static InterfaceC306620BtJ LIZLLL() {
        InterfaceC1702506eq interfaceC1702506eq;
        TeamFightContext teamFightContextLIZJ = LIZJ();
        if (teamFightContextLIZJ != null && (interfaceC1702506eq = (InterfaceC1702506eq) teamFightContextLIZJ.c.LIZ(teamFightContextLIZJ, TeamFightContext.k[0])) != null) {
            return (InterfaceC306620BtJ) interfaceC1702506eq.getValue();
        }
        return null;
    }

    @JvmStatic
    public static boolean LIZ() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        TeamFightContext teamFightContextLIZJ = LIZJ();
        if (teamFightContextLIZJ != null && (interfaceC1162204ZtZk1 = teamFightContextLIZJ.Zk1()) != null) {
            int iIntValue = interfaceC1162204ZtZk1.getValue().intValue();
            if (LJIIIIZZ() && iIntValue > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static ILinkMicTeamFightInfo LIZIZ() {
        TeamFightContext teamFightContextLIZJ = LIZJ();
        if (teamFightContextLIZJ != null && teamFightContextLIZJ.b) {
            InterfaceC306620BtJ interfaceC306620BtJLIZLLL = LIZLLL();
            if (interfaceC306620BtJLIZLLL != null) {
                return interfaceC306620BtJLIZLLL.LLJLILLLLZIIL();
            }
            return null;
        }
        TeamFightContext teamFightContextLIZJ2 = LIZJ();
        if (teamFightContextLIZJ2 != null) {
            return teamFightContextLIZJ2.zT0();
        }
        return null;
    }

    public static boolean LJ() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        TeamFightContext teamFightContextLIZJ = LIZJ();
        if (teamFightContextLIZJ != null && teamFightContextLIZJ.b) {
            InterfaceC306620BtJ interfaceC306620BtJLIZLLL = LIZLLL();
            if (interfaceC306620BtJLIZLLL != null && interfaceC306620BtJLIZLLL.a4()) {
                return true;
            }
            return false;
        }
        TeamFightContext teamFightContextLIZJ2 = LIZJ();
        if (teamFightContextLIZJ2 != null && (interfaceC1162204ZtAl1 = teamFightContextLIZJ2.al1()) != null && interfaceC1162204ZtAl1.getValue().intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJFF() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        TeamFightContext teamFightContextLIZJ = LIZJ();
        if (teamFightContextLIZJ != null && teamFightContextLIZJ.b) {
            InterfaceC306620BtJ interfaceC306620BtJLIZLLL = LIZLLL();
            if (interfaceC306620BtJLIZLLL != null && interfaceC306620BtJLIZLLL.f4()) {
                return true;
            }
            return false;
        }
        TeamFightContext teamFightContextLIZJ2 = LIZJ();
        if (teamFightContextLIZJ2 != null && (interfaceC1162204ZtAl1 = teamFightContextLIZJ2.al1()) != null && interfaceC1162204ZtAl1.getValue().intValue() == 3) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJI() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        TeamFightContext teamFightContextLIZJ = LIZJ();
        if (teamFightContextLIZJ != null && teamFightContextLIZJ.b) {
            InterfaceC306620BtJ interfaceC306620BtJLIZLLL = LIZLLL();
            if (interfaceC306620BtJLIZLLL != null && interfaceC306620BtJLIZLLL.ce()) {
                return true;
            }
            return false;
        }
        TeamFightContext teamFightContextLIZJ2 = LIZJ();
        if (teamFightContextLIZJ2 != null && (interfaceC1162204ZtAl1 = teamFightContextLIZJ2.al1()) != null && interfaceC1162204ZtAl1.getValue().intValue() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LJII() {
        TeamFightContext teamFightContextLIZJ;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        TeamFightContext teamFightContextLIZJ2 = LIZJ();
        if ((teamFightContextLIZJ2 == null || !teamFightContextLIZJ2.b) && (teamFightContextLIZJ = LIZJ()) != null && (interfaceC1162204ZtAl1 = teamFightContextLIZJ.al1()) != null && interfaceC1162204ZtAl1.getValue().intValue() == 5) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJIIIIZZ() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        Integer value;
        TeamFightContext teamFightContextLIZJ = LIZJ();
        if (teamFightContextLIZJ != null && teamFightContextLIZJ.b) {
            InterfaceC306620BtJ interfaceC306620BtJLIZLLL = LIZLLL();
            if (interfaceC306620BtJLIZLLL == null || !interfaceC306620BtJLIZLLL.isTeamFightShowing()) {
                return false;
            }
            return true;
        }
        TeamFightContext teamFightContextLIZJ2 = LIZJ();
        if (teamFightContextLIZJ2 == null || (interfaceC1162204ZtAl1 = teamFightContextLIZJ2.al1()) == null || (value = interfaceC1162204ZtAl1.getValue()) == null) {
            return false;
        }
        if (value.intValue() != 1 && value.intValue() != 2 && value.intValue() != 3) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(int r2, int r3) {
        /*
            boolean r0 = LJIIIIZZ()
            if (r0 == 0) goto L2e
            if (r2 > 0) goto L15
            if (r3 <= 0) goto L2e
            r0 = 0
            boolean r0 = X.C308510BwM.LJI(r0)
            if (r0 == 0) goto L29
            int r2 = X.C308510BwM.LIZIZ(r3)
        L15:
            com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext r0 = LIZJ()
            if (r0 == 0) goto L28
            X.04Zt r1 = r0.Zk1()
            if (r1 == 0) goto L28
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.setValue(r0)
        L28:
            return
        L29:
            int r2 = X.C308510BwM.LIZLLL(r3)
            goto L15
        L2e:
            r2 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C306630BtK.LJIIIZ(int, int):void");
    }
}
