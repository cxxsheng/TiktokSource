package X;

import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0BtE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306570BtE {
    @JvmStatic
    public static C306580BtF LIZIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(InterfaceC309000Bx9.class);
        if (c1627510sLSLJFF instanceof C306580BtF) {
            return (C306580BtF) c1627510sLSLJFF;
        }
        return null;
    }

    public static int LIZ() {
        IGuestBattleInfo value;
        C306580BtF c306580BtFLIZIZ = LIZIZ();
        if (c306580BtFLIZIZ != null && (value = c306580BtFLIZIZ.Zk1().getValue()) != null) {
            return value.getBattleStage();
        }
        return 0;
    }

    @JvmStatic
    public static InterfaceC306560BtD LIZJ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C306580BtF c306580BtFLIZIZ = LIZIZ();
        if (c306580BtFLIZIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) c306580BtFLIZIZ.b.LIZ(c306580BtFLIZIZ, C306580BtF.l[0])) != null) {
            return (InterfaceC306560BtD) interfaceC1702506eq.getValue();
        }
        return null;
    }

    @JvmStatic
    public static boolean LIZLLL() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl12;
        C306580BtF c306580BtFLIZIZ = LIZIZ();
        if (c306580BtFLIZIZ != null && (interfaceC1162204ZtAl12 = c306580BtFLIZIZ.al1()) != null && interfaceC1162204ZtAl12.getValue().intValue() == 1) {
            return true;
        }
        C306580BtF c306580BtFLIZIZ2 = LIZIZ();
        if (c306580BtFLIZIZ2 != null && (interfaceC1162204ZtAl1 = c306580BtFLIZIZ2.al1()) != null && interfaceC1162204ZtAl1.getValue().intValue() == 4) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        Integer value;
        C306580BtF c306580BtFLIZIZ = LIZIZ();
        if (c306580BtFLIZIZ != null && (interfaceC1162204ZtAl1 = c306580BtFLIZIZ.al1()) != null && (value = interfaceC1162204ZtAl1.getValue()) != null) {
            if (value.intValue() == 1 || value.intValue() == 4 || value.intValue() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }
}
